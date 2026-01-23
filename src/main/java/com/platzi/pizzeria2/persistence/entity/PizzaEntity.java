package com.platzi.pizzeria2.persistence.entity;
//todos los imports se hacen mediante Jakarta
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//indica que se comporte como una entidad que serra traducida a tabla
@Entity
//se declara el nombre que queramos que tenga en la BD
@Table(name = "Pizza")
//con lombok podemos generar los getter y setter y NoArgConstruct mencionandolos
@Getter
@Setter
@NoArgsConstructor
public class PizzaEntity {
    //indica que sera la Clave primaria
    @Id
    //genera un valor automatico cada que se genera un valor y el Identity aumenta a 1
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    //indicamos el nombre del atributo que ira la columna
    //nullable indica que eses atributo nunca puede ser nulo
    @Column(name = "id_pizza", nullable = false)
    private Integer idPizza;

    //que el atributo no sea nulo
    //que tenga un tamañp de texto de 30
    // y es unico no puede existir el nombre 2 veces
    @Column(nullable = false, length = 30, unique = true)
    private String name;

    //es unico no puede existir el nombre 2 veces
    //que tenga un tamañp de texto de 150
    @Column(nullable = false, length = 150)
    private String description;

    //es unico no puede existir el nombre 2 veces
    //aqui se define la columna con el parametro columndefinition
    @Column(nullable = false, columnDefinition = "Decimal(5,2)")
    private Double price;

    //con Tinyint mencionamos que es booleano
    @Column(columnDefinition = "TINYINT")
    private Boolean vegetarian;

    //con Tinyint mencionamos que es booleano
    @Column(columnDefinition = "TINYINT")
    private Boolean vegan;

    //con Tinyint mencionamos que es booleano
    //es unico no puede existir el nombre 2 veces
    @Column(columnDefinition = "TINYINT", nullable = false)
    private Boolean available;

}
