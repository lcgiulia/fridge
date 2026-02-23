package dev.java10x.Fridge.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity//toda classe persistida na camada repository, tudo o que for colocado vai ter tabela no banco de dados.
@Table(name="food_table")// se quiser dar nome na tabela

public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)// para que o java entenda que a ordem é sequencial

    private Long id;
    private String name;
    private Integer quantity;
    private LocalDate expirationDate;


    public Food() {
    }

    public Food(Long id, String name, Integer quantity, LocalDate expirationDate) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.expirationDate = expirationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }
}
