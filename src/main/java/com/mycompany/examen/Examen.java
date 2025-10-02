/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examen;

import dao.SuperHeroeDAO;
import java.util.List;
import modelo.SuperHeroe;

/**
 *
 * @author luisb
 */
public class Examen {

    public static void main(String[] args) {
        SuperHeroeDAO dao = new SuperHeroeDAO();
        
        SuperHeroe h1 = new SuperHeroe(
                "Batman",
                SuperHeroe.Universo.DC,
                "I am Batman!",
                "Bruce Wayne",
                "Empresario",
                "Gotham City"
        );

        SuperHeroe h2 = new SuperHeroe(
                "Spider-Man",
                SuperHeroe.Universo.MARVEL,
                "Con un gran poder, viene una gran responsabilidad",
                "Peter Parker",
                "Fotógrafo",
                "Nueva York"
        );

        SuperHeroe h3 = new SuperHeroe(
                "Spawn",
                SuperHeroe.Universo.INDEPENDIENTE,
                "¡Regresé del infierno!",
                "Al Simmons",
                "Ex-militar",
                "Nueva York"
        );
        
        dao.insertar(h1);
        dao.insertar(h2);
        dao.insertar(h3);
        
        
        List<SuperHeroe> lista1 = dao.listar();
        
        for(SuperHeroe e: lista1) {
            System.out.println(e.toString());
        }
        
        h1.setNombre("chapulin colorado");
        dao.actualizar(h1);
        
        List <SuperHeroe> lista2 = dao.listar();
        
        for (SuperHeroe e : lista2) {
            System.out.println(e.toString()); }
        
        dao.eliminar(h1.getId());
        
        List <SuperHeroe> lista3 = dao.listar();
        
        for (SuperHeroe e : lista3) {
            System.out.println(e.toString()); }
    
    }
}
