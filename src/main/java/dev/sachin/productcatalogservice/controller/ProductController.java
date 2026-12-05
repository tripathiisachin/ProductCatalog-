package dev.sachin.productcatalogservice.controller;

import dev.sachin.productcatalogservice.dtos.Categorydto;
import dev.sachin.productcatalogservice.dtos.Productdto;
import dev.sachin.productcatalogservice.model.Product;
import dev.sachin.productcatalogservice.service.DummyProductService;
import dev.sachin.productcatalogservice.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private IProductService productService;

    public ProductController(IProductService productService) {

        this.productService = productService;
    }

    @GetMapping
    List<Product>getAllProducts(){
        return  List.of();
    }
  @GetMapping("/{id}")
  ResponseEntity<Productdto> getProductById(@PathVariable("id") Long id){
        if(id < 0){
            return new ResponseEntity<>((HttpHeaders)null,HttpStatus.BAD_REQUEST);
        }
        Product product = productService.getProductById(id);
  return  new ResponseEntity<>(from (product), HttpStatus.OK);
    }

    private  Productdto from (Product product){
        Productdto productdto = new Productdto();
        productdto.setName(product.getName());
        productdto.setDescription(product.getDescription());
        productdto.setPrice(product.getPrice());

        Categorydto categorydto = new Categorydto();
        categorydto.setDescription(product.getCategory().getDescription());
        categorydto.setId(product.getCategory().getId());
        categorydto.setName(product.getCategory().getName());

        productdto.setCategory(categorydto);
        return productdto;
    }
}
