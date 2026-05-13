//
 // BEFORE DATABASE IMPLEMENTATION
//

// package com.tuapp.api;

// public class Pokemon {

//     // Atributos del producto 
//     private int id;
//     private String nombre;
//     private double attackPoints;
//     private double defensePoints;

//     // Constructor 
//     public Pokemon(int id, String nombre, double attackPoints, double defensePoints) {
//         this.id = id;
//         this.nombre = nombre;
//         this.attackPoints = attackPoints;
//         this.defensePoints = defensePoints;
//     }

//     // Getters 
//     public int getId() {
//         return id;
//     }

//     public String getNombre() {
//         return nombre;
//     }

//     public double getAttackPoints() {
//         return attackPoints;
//     }

//     public double getDefensePoints() {
//         return defensePoints;
//     }
// }


package com.tuapp.api;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Represents a Pokemon entity mapped to the "pokemon" table in the database.
 */
@Entity
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private double attackPoints;
    private double defensePoints;

    // Default constructor required by JPA
    public Pokemon() {}

    public Pokemon(String nombre, double attackPoints, double defensePoints) {
        this.nombre = nombre;
        this.attackPoints = attackPoints;
        this.defensePoints = defensePoints;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getAttackPoints() { return attackPoints; }
    public double getDefensePoints() { return defensePoints; }
    public void setId(int id) { this.id = id; }
}