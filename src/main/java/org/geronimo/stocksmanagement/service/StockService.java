package org.geronimo.stocksmanagement.service;

import org.geronimo.stocksmanagement.model.Stock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StockService {

    private final List<Stock> stocks = new ArrayList<>();

    public List<Stock> getAllStocks() {
        return stocks;
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }
}
