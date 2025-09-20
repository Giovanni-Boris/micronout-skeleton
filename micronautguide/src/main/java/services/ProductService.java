package services;

import jakarta.inject.Singleton;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Singleton
public class ProductService {

    private final Map<Integer, String> products = new HashMap<>();

    public ProductService() {
        products.put(1, "Laptop");
        products.put(2, "Mouse");
        products.put(3, "Teclado");
    }

    public List<String> listAll() {
        return new ArrayList<>(products.values());
    }

    public String getById(Integer id) {
        return products.get(id);
    }

    public String add(Integer id, String name) {
        products.put(id, name);
        return name;
    }
}