package com.example.offlinebiz.data;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.example.offlinebiz.data.dao.*;
import com.example.offlinebiz.data.model.*;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class DataRepository {

    private final PartyDao partyDao;
    private final ItemDao itemDao;
    private final TransactionDao transactionDao;
    private final PaymentDao paymentDao;
    private final StockDao stockDao;
    private final AppDatabase db;
    private final ExecutorService executor;

    private static volatile DataRepository INSTANCE;

    public static DataRepository getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (DataRepository.class) {
                if (INSTANCE == null) {
                    INSTANCE = new DataRepository(context);
                }
            }
        }
        return INSTANCE;
    }

    private DataRepository(Context context) {
        db = AppDatabase.getDatabase(context);
        partyDao = db.partyDao();
        itemDao = db.itemDao();
        transactionDao = db.transactionDao();
        paymentDao = db.paymentDao();
        stockDao = db.stockDao();
        executor = AppDatabase.databaseWriteExecutor;
    }

    // Party Operations
    public LiveData<List<Party>> getAllParties() { return partyDao.getAllParties(); }
    public LiveData<Integer> getPartyCount() { return partyDao.getPartyCount(); }
    public void insertParty(Party party) { executor.execute(() -> partyDao.insert(party)); }
    public void updateParty(Party party) { executor.execute(() -> partyDao.update(party)); }
    public void deleteParty(Party party) { executor.execute(() -> partyDao.delete(party)); }

    // Item Operations
    public LiveData<List<Item>> getAllItems() { return itemDao.getAllItems(); }
    public LiveData<Integer> getItemCount() { return itemDao.getItemCount(); }
    public void insertItem(Item item) { executor.execute(() -> itemDao.insert(item)); }
    public void updateItem(Item item) { executor.execute(() -> itemDao.update(item)); }

    // Transaction Operations
    public LiveData<List<Transaction>> getRecentTransactions() { return transactionDao.getRecentTransactions(); }
    public LiveData<List<Transaction>> getTransactionsForParty(long partyId) { return transactionDao.getTransactionsForParty(partyId); }
    
    /**
     * Atomic transaction: Sale/Purchase
     * 1. Insert Transaction Header
     * 2. Insert Transaction Items
     * 3. Insert StockTx (Update Stock)
     * 4. (Implicitly) Ledger is updated via queries, but we could update Party balance field if optimization needed.
     */
    public void insertTransaction(Transaction transaction, List<TransactionItem> items) {
        executor.execute(() -> {
            db.runInTransaction(() -> {
                // 1. Insert Header
                long txId = transactionDao.insertTransaction(transaction);
                
                // 2. Prepare Items with txId
                for (TransactionItem item : items) {
                    item.transactionId = txId;
                    
                    // 3. Update Stock
                    double qtyChange = transaction.type.equals("SALE") ? -item.quantity : item.quantity; // Sale reduces, Purchase increases
                    StockTx stockTx = new StockTx(item.itemId, qtyChange, transaction.date, transaction.type, txId, "New " + transaction.type);
                    stockDao.insert(stockTx);
                    
                    // Update Item stats if needed (e.g. recent purchase rate)
                    /* 
                    if (transaction.type.equals("PURCHASE")) {
                        Item i = itemDao.getItemById(item.itemId);
                        i.purchaseRate = item.rate;
                        itemDao.update(i);
                    }
                    */ 
                }
                
                // Insert Items batch
                transactionDao.insertTransactionItems(items);
            });
        });
    }

    public void insertPayment(Payment payment) {
        executor.execute(() -> paymentDao.insert(payment));
    }
}
