package com.shopping.dao;

import com.shopping.entity.PriceHistory;
import java.util.List;

public interface PriceHistoryDao {
    void addPriceHistory(PriceHistory priceHistory);
    List<PriceHistory> getPriceHistoryByProductId(int productId);
    List<PriceHistory> getPriceHistoryByProductId(int productId, int limit);
    PriceHistory getLatestPriceHistory(int productId);
}
