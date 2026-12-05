package dev.sachin.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter

public class Productdto {
    private  String name ;
    private  Double price;
    private  String description ;
    private Categorydto  category;
}
