package dev.sachin.productcatalogservice.model;

import dev.sachin.productcatalogservice.model.enums.State;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Getter
@Setter
public class BaseEntity {

    private  Long id;
    private Date createdAt;
    private  Date lastupdatedAt;
    private State state;
}
