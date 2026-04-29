/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CreateConnection;
import modelo.modeloPelicula;

import java.sql.*;

public class daoPelicula {
    
    
    private final CreateConnection neon = new CreateConnection();
    String qry;
    
    public boolean guardar(modeloPelicula MP){
    
        qry="insert into pelicula(id, titulo, director, lanzamiento, duracion, genero, idioma, descripcion, recaudacion, estudiante, stock) values(?,?,?,?,?,?,?,?,?,?,?)";
        
        try(
                Connection cn = neon.getConnection();
                PreparedStatement ps = cn.prepareStatement(qry);
                ){
        ps.setInt(1, MP.getId());
        ps.setString(2, MP.getTitulo());
        ps.setString(3, MP.getDirector());
        ps.setInt(4, MP.getLanzamiento());
        ps.setInt(5, MP.getDuracion());
        ps.setString(6,MP.getGenero());
        ps.setString(7, MP.getIdioma());
        ps.setString(8, MP.getDescripcion());
        ps.setDouble(9, MP.getRecaudacion());
        ps.setString(10, MP.getEstudiante());
        ps.setInt(11, MP.getStock());
        
        ps.executeUpdate();
        
        cn.close();
        ps.close();
        
        return true;
        
        }catch(SQLException e){
            System.out.println(e.getStackTrace());
        }
        
        return false;
    }
    
    public boolean actualizar(modeloPelicula MP){
    
        qry="update pelicula set id=?, titulo=?, director=?, lanzamiento=?, duracion=?, genero=?, idioma=?, descripcion=?, recaudacion=?, estudiante=?, stock=? where id=?";
    
        try(
                Connection cn = neon.getConnection();
                PreparedStatement ps = cn.prepareStatement(qry);
                ){
        
            ps.setInt(1, MP.getId());
        ps.setString(2, MP.getTitulo());
        ps.setString(3, MP.getDirector());
        ps.setInt(4, MP.getLanzamiento());
        ps.setInt(5, MP.getDuracion());
        ps.setString(6,MP.getGenero());
        ps.setString(7, MP.getIdioma());
        ps.setString(8, MP.getDescripcion());
        ps.setDouble(9, MP.getRecaudacion());
        ps.setString(10, MP.getEstudiante());
        ps.setInt(11, MP.getStock());
        ps.setInt(12, MP.getId());
        
        ps.executeUpdate();
        cn.close();
        ps.close();
        return true;
        }catch(SQLException e){
            System.out.println(e.getStackTrace());
        }
        return false;
    }
    
    public boolean eliminar(int id){
    
        qry="delete from pelicula where id=?";
        
        try(
                Connection cn = neon.getConnection();
                PreparedStatement ps = cn.prepareStatement(qry)
                ){
        
        ps.setInt(1, id);
        
        ps.executeUpdate();
        
        cn.close();
       ps.close();
       
       return true;
        }catch(SQLException e){
            System.out.println(e.getStackTrace());
        }
        return false;
    }
    
    public modeloPelicula consultar(int id){
        modeloPelicula MP = null;
    
        qry="select * from pelicula where id=?";
        
        try(
                Connection cn = neon.getConnection();
                PreparedStatement ps = cn.prepareStatement(qry);
                ){
        
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
            
                MP = new modeloPelicula(
                
                        rs.getInt(MP.getId()),
                        rs.getString(MP.getTitulo()),
                        rs.getString(MP.getDirector()),
                        rs.getInt(MP.getLanzamiento()),
                        rs.getInt(MP.getDuracion()),
                        rs.getString(MP.getGenero()),
                        rs.getString(MP.getIdioma()),
                        rs.getString(MP.getDescripcion()),
                        rs.getDouble(MP.getRecaudacion()),
                        rs.getString(MP.getEstudiante()),
                        rs.getInt(MP.getStock())
                        
                );
                
            }
            
                            if(MP == null){
                
                    System.out.println("No existe la pelicula");
                }
                            
                            cn.close();
                            ps.close();
        }catch(SQLException e){
        
            System.out.println(e.getStackTrace());
        }
        
        return MP;
    }
}
