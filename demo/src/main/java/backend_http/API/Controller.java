package backend_http.API;

import backend_http.model.products;
import backend_http.service.productsS;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("api/products")
@RequiredArgsConstructor
public class Controller {
    // misma logica que en mi service
    private final productsS s;

    @GetMapping("/search")
    public List<products> getAll(){
        return s.findAllProducts();
    }



}
