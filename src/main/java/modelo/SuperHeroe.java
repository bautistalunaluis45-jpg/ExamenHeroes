/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

/**
 *
 * @author luisb
 */
@Entity
@Table(name = "heroes")
public class SuperHeroe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    
    @Column(unique=true, nullable=false, length = 50)
    String nombre;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    Universo universo;
    
    public enum Universo {
        MARVEL, DC, INDEPENDIENTE
    }
    
    @Embedded
    IdentidadSecreta identidadSecreta;
    
    @Transient()
    String fraseIconica;

    public SuperHeroe(String nombre, Universo universo, String fraseIconica, String nombreReal, String ocupacion, String ciudad) {
        this.nombre = nombre;
        this.universo = universo;
        this.identidadSecreta = new IdentidadSecreta(nombreReal, ciudad, ocupacion);
        this.fraseIconica = fraseIconica;
    }
    
    public SuperHeroe() {}
    

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Universo getUniverso() {
        return universo;
    }

    public void setUniverso(Universo universo) {
        this.universo = universo;
    }

    public IdentidadSecreta getIdentidadSecreta() {
        return identidadSecreta;
    }

    public void setIdentidadSecreta(IdentidadSecreta identidadSecreta) {
        this.identidadSecreta = identidadSecreta;
    }

    public String getFraseIconica() {
        return fraseIconica;
    }

    public void setFraseIconica(String fraseIconica) {
        this.fraseIconica = fraseIconica;
    }
    
    
}
