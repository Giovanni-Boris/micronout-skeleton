package controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.QueryValue;
import jakarta.inject.Inject;
import services.ProductService;

import java.util.List;

@Controller("/products")
public class ProductController {

    @Inject
    private ProductService productService;

    @Get("/")
    public List<String> listAll() {
        return productService.listAll();
    }

    @Get("/{id}")
    public String getById(Integer id) {
        return productService.getById(id);
    }

    @Post("/")
    public String add(@QueryValue Integer id, @QueryValue String name) {
        return productService.add(id, name);
    }
}