package com.re.nanglucss08.service;

import com.re.nanglucss08.model.Product;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class ProductService {

    private List<Product> products = new ArrayList<>();
    private AtomicLong idGen = new AtomicLong(1);

    public List<Product> findAll() {
        return products;
    }

    public void save(Product p) {
        p.setId(idGen.getAndIncrement());
        products.add(p);
    }

    public Product findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst().orElse(null);
    }

    public void update(Product product) {
        Product old = findById(product.getId());
        if (old != null) {
            old.setProductName(product.getProductName());
            old.setCategory(product.getCategory());
            old.setPrice(product.getPrice());
            old.setStock(product.getStock());
            old.setDescription(product.getDescription());
        }
    }

    public void delete(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return products;

        String key = keyword.toLowerCase();

        return products.stream()
                .filter(p -> p.getProductName().toLowerCase().contains(key)
                        || p.getCategory().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    public List<Product> sort(List<Product> list, String field, String dir) {
        if (field == null || field.isEmpty()) return list;

        Comparator<Product> comparator = null;

        switch (field) {
            case "name":
                comparator = Comparator.comparing(Product::getProductName, String.CASE_INSENSITIVE_ORDER);
                break;
            case "price":
                comparator = Comparator.comparing(Product::getPrice);
                break;
            case "stock":
                comparator = Comparator.comparing(Product::getStock);
                break;
        }

        if (comparator == null) return list;

        if ("desc".equalsIgnoreCase(dir)) {
            comparator = comparator.reversed();
        }

        list.sort(comparator);
        return list;
    }

    public List<Product> paginate(List<Product> list, int page, int size) {
        if (list == null || list.isEmpty()) return new ArrayList<>();

        int start = page * size;

        if (start >= list.size()) return new ArrayList<>();

        int end = Math.min(start + size, list.size());

        return list.subList(start, end);
    }
}
