package backend_http.service;

import backend_http.model.products;

import java.util.List;

public interface productsI {
    List<products> findAllProducts();

}
