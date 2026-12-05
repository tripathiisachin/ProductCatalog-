package dev.sachin.productcatalogservice.service;

import dev.sachin.productcatalogservice.dtos.DummyJsonProductDto;
import dev.sachin.productcatalogservice.model.Category;
import dev.sachin.productcatalogservice.model.Product;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class DummyProductService implements  IProductService {

    private final RestTemplate restTemplate;

    public DummyProductService(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    @Override
    public Product getProductById(Long id) {
        try {
            ResponseEntity<DummyJsonProductDto> response = restTemplate.getForEntity(
                    "https://dummyjson.com/products/{id}",
                    DummyJsonProductDto.class,
                    id
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return from(response.getBody());
            }
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
        return null;
    }
    private  Product from(DummyJsonProductDto dto){
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getTitle());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setImageUrl(dto.getThumbnail());

        Category category = new Category();
        category.setName(dto.getCategory());
        product.setCategory(category);
        return product;

    }
}
