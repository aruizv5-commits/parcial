/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.daoPelicula;
import modelo.modeloPelicula;

public class ControladorPelicula {
    
    private final daoPelicula pelidao = new daoPelicula();
    
    public boolean GuardarPeli(int id, String titulo, String director, int lanzamiento, int duracion, String genero,String idioma, String descripcion, double recaudacion, String estudiante, int Stock){
    
        modeloPelicula MP = new modeloPelicula(id, titulo, director, lanzamiento, duracion, genero, idioma, descripcion, recaudacion, estudiante, Stock);
        
    return pelidao.guardar(MP);
        
    }
            
        public boolean ActualizarPeli(int id, String titulo, String director, int lanzamiento, int duracion, String genero,String idioma, String descripcion, double recaudacion, String estudiante, int Stock){
    
        modeloPelicula MP = new modeloPelicula(id, titulo, director, lanzamiento, duracion, genero, idioma, descripcion, recaudacion, estudiante, Stock);
        
    return pelidao.actualizar(MP);
        
    }
        
        public boolean Eliminar(int id){
        
            return pelidao.eliminar(id);
        }
        
        public modeloPelicula consultar(int id){
        
            return pelidao.consultar(id);
        }
}
