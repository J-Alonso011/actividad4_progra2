/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
/**
 *
 * @author alons
 */
public class Puesto {
        Conexion cn;
        private int id;
        private String puesto;

    public Puesto(){}
    public Puesto(int id,String puesto) {
        this.puesto = puesto;
        this.id=id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    
    public HashMap leer(){
    HashMap<String, String> drop = new HashMap();
    try{
    cn = new Conexion();
    cn.abrir_conexion();
    String query = "select id_puesto as id, puesto from puestos;";
     ResultSet consulta= cn.conexionBD.createStatement().executeQuery(query);
     
     while (consulta.next()){
         drop.put(consulta.getString("id_puesto"), consulta.getString("puesto"));
     }
    
    
    }catch(SQLException ex){
        System.out.println("error"+ex.getMessage());
    }
    return drop;
    
    }
    
   
}
