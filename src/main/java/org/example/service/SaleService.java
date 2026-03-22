package org.example.service;

import org.example.model.Sale;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class SaleService {
    private static SaleService instance;
    private Map<Long, Sale> sales = new ConcurrentHashMap<>();
    private AtomicLong idCounter = new AtomicLong(1);

    private SaleService() {
        // Exemple initial [cite: 77-86]
        addSale(new Sale(null, "2026-03-20", "Laptop HP", 2, 5500.0, "Ali Benjelloun", "Rabat"));
    }

    public static synchronized SaleService getInstance() {
        if (instance == null) instance = new SaleService();
        return instance;
    }

    public List<Sale> getAllSales() { return new ArrayList<>(sales.values()); } [cite: 90]

    public Sale getSaleById(Long id) { return sales.get(id); } [cite: 91]

    public Sale addSale(Sale sale) {
        if (sale.getId() == null) sale.setId(idCounter.getAndIncrement()); [cite: 93]
        sale.setTotal(sale.getPrice() * sale.getQuantity()); // Calcul du total [cite: 93]
        sales.put(sale.getId(), sale);
        return sale;
    }

    public Sale updateSale(Long id, Sale sale) {
        if (!sales.containsKey(id)) return null;
        sale.setId(id);
        sale.setTotal(sale.getPrice() * sale.getQuantity());
        sales.put(id, sale);
        return sale;
    } [cite: 94]

    public boolean deleteSale(Long id) { return sales.remove(id) != null; } [cite: 95]

    public int countSales() { return sales.size(); } [cite: 96]
}