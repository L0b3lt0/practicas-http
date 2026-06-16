package backend_http.service;

import backend_http.model.products;
import backend_http.repository.productsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class productsS implements productsI{
    // supuestamente LOOMBOK, LO QUE TIENE ES QUE YO NO LO USO A MENOS QUE TENGA UN FINAL
    private final productsRepository pr;
    @Override
    public List<products> findAllProducts() {
        return pr.findAll();
    }
}
