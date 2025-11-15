package com.gtechsolutions.usermanagementservice.entity;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Document(collection = "addresses")
public class Address {
    @Id
    private String id;
    private String street;
    private String city;
    private String state;
    private String country;
    private String zipCode;
}
