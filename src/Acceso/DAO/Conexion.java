package Acceso.DAO;

import Acceso.DTO.DatosDTO;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
    
    private final String DB="interpract_4";
    private final String usr="root";
    private final String pwd="240323";
    private final String puerto="3307";
    String url="jdbc:mysql://localhost:3307/interpract_4";
    Connection conexion = null;
    
    List<DatosDTO>Listadatos = new ArrayList<>();
    
    public void abrirconexion(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = (Connection) DriverManager.getConnection(url, usr, pwd);
        } catch (ClassNotFoundException ex){
            
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void cerrarconexion(){
        try {
            conexion.close();
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public boolean leerdatos() throws SQLException{
        boolean estado = true;
        PreparedStatement ps;
        DatosDTO datosdto;
        try{
          ps = conexion.prepareStatement("select * from datos");
          ResultSet rs = ps.executeQuery();
          while(rs.next()){
              datosdto = new DatosDTO();
              datosdto.setId(rs.getInt("ID"));
              datosdto.setNombre(rs.getString("Nombre"));
              datosdto.setEdad(rs.getInt("Edad"));
              datosdto.setCorreo(rs.getString("Correo"));
              Listadatos.add(datosdto);
              
          }
        }catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
            estado = false;
        }
      
        return estado;
    }
    
    public boolean guardardatos(DatosDTO datosDTO){
        try {
            PreparedStatement ps;
            ps = conexion.prepareStatement("insert into Datos(Nombre,Edad,Correo) values (?, ?, ?)");
            ps.setString(1, datosDTO.getNombre());
            ps.setInt(2, datosDTO.getEdad());
            ps.setString(3, datosDTO.getCorreo());
            ps.execute();
            
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
    }
    
    public boolean ActualizaDatos(DatosDTO datosDTO){
        PreparedStatement ps;
        try {
            ps = conexion.prepareStatement("update Datos set Nombre = ?, Edad = ?, Correo = ? where id = ?");
            ps.setString(1, datosDTO.getNombre());
            ps.setInt(2, datosDTO.getEdad());
            ps.setString(3, datosDTO.getCorreo());
            ps.setInt(4, datosDTO.getId());
            ps.execute();
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
       
    }
    
    public boolean borrarDatos(int id){
        PreparedStatement ps;
        try {
            ps = conexion.prepareStatement("delete from datos where id = ?");
            ps.setInt(1, id);
            ps.execute();
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
    }

    
    public List<DatosDTO> Listado(){
        return Listadatos;
    }
    
}
