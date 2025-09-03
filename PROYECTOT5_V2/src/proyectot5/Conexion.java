/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectot5;

import com.mysql.jdbc.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Alondra
 */
public class Conexion {
    private Connection oConexion;
    
    public Conexion(){
        this.oConexion = null;
    }
    
    public Connection conectar() throws SQLException{
        try{  
            Class.forName("com.mysql.jdbc.Driver");
            oConexion = (Connection)DriverManager.getConnection("jdbc:mysql://localhost/proyectot5?autoReconnect=true&useSSL=false","root","asd123ZXC");  
            //JOptionPane.showMessageDialog(null, "Conexión exitosa");
        }catch(ClassNotFoundException ex){
            JOptionPane.showMessageDialog(null, "Error de conexion" + ex.toString());
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "Error de conexion" + ex.toString());
        }
        return oConexion;
    }
    
    public void desconectar(){
        try{
            oConexion.close();
            //JOptionPane.showMessageDialog(null, "Desconexión exitosa.");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "Error de desconexion" + ex.toString());
        }
    }
    
    
    // TABLA EMPLEADO  
    public void altaEmpleado(String idEmp, String nombre1Emp, String nombre2Emp, String apPatEmp, 
            String apMatEmp, int diaContEmp,int mesContEmp,int añoContEmp,String calleEmp,int numeroEmp,String coloniaEmp, String cpEmp,
            String cdEmp,String horarioEntEmp,String horarioSalEmp,String nssEmpSupervisa,String idJefe) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO Empleado (idEmp, nombre1Emp, nombre2Emp, apPatEmp, apMatEmp, diaContEmp, mesContEmp, añoContEmp, calleEmp, numeroEmp,"
                + " coloniaEmp, cpEmp, cdEmp, horarioSalEmp, horarioEntEmp, nssEmpSupervisa,idJefe) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setString(2, nombre1Emp);
        pST.setString(3, nombre2Emp);
        pST.setString(4, apPatEmp);
        pST.setString(5, apMatEmp);
        pST.setInt(6, diaContEmp);
        pST.setInt(7, mesContEmp);
        pST.setInt(8, añoContEmp);
        pST.setString(9, calleEmp);
        pST.setInt(10, numeroEmp);
        pST.setString(11, coloniaEmp);
        pST.setString(12, cpEmp);
        pST.setString(13, cdEmp);
        pST.setString(14, horarioEntEmp);
        pST.setString(15, horarioSalEmp);
        pST.setString(16, nssEmpSupervisa);
        pST.setString(17, idJefe); 
       
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del empleado" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarEmpleado(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM empleado"); //cambiar a empleado
        
        Object[]arr= new Object[17];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getString(3);
            arr[3]=oRset.getString(4);
            arr[4]=oRset.getString(5);
            arr[5]=oRset.getInt(6);
            arr[6]=oRset.getInt(7);
            arr[7]=oRset.getInt(8);
            arr[8]=oRset.getString(9);
            arr[9]=oRset.getInt(10);   
            arr[10]=oRset.getString(11);
            arr[11]=oRset.getString(12);
            arr[12]=oRset.getString(13);
            arr[13]=oRset.getString(14);
            arr[14]=oRset.getString(15);
            arr[15]=oRset.getString(16);
            arr[16]=oRset.getString(17);       
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }   
    
    public void bajaEmpleado(String idEmp) throws SQLException{
        conectar();
        
        String cad = "DELETE FROM empleado WHERE idEmp = '" + idEmp +"'";

        PreparedStatement oPS;
        try
        {
            oPS = oConexion.prepareStatement(cad);
            oPS.execute();
        }catch(SQLException ex){
            JOptionPane.showConfirmDialog(null,"Error de SQL!!"+ex.getMessage());
        }
        
        desconectar();
    }
    
    public void modificarEmpleado(String idEmp, String nombre1Emp, String nombre2Emp,
                                 String apPatEmp, String apMatEmp, int diaContEmp, int mesContEmp,
                                 int añoContEmp,  String calleEmp, int numeroEmp, String coloniaEmp, String cpEmp, String cdEmp,String horarioEntEmp,
                                 String horarioSalEmp,String nssEmpSupervisa,String idJefe) throws SQLException{
    conectar();

    String query = "UPDATE empleado SET nombre1Emp = ?, nombre2Emp = ?, apPatEmp = ?, apMatEmp = ?, diaContEmp = ?, mesContEmp = ?, añoContEmp = ?, calleEmp = ?, numeroEmp = ?, coloniaEmp = ?, cpEmp = ?, cdEmp = ?, horarioEntEmp = ?, horarioSalEmp = ?, nssEmpSupervisa = ?, idJefe = ? WHERE idEmp = ?";

    try {
        PreparedStatement statement = oConexion.prepareStatement(query);
        statement.setString(1, nombre1Emp);
        statement.setString(2, nombre2Emp);
        statement.setString(3, apPatEmp);
        statement.setString(4, apMatEmp);
        statement.setInt(5, diaContEmp);
        statement.setInt(6, mesContEmp);
        statement.setInt(7, añoContEmp);
        statement.setString(8, calleEmp);
        statement.setInt(9, numeroEmp);
        statement.setString(10, coloniaEmp);
        statement.setString(11, cpEmp);
        statement.setString(12, cdEmp);
        statement.setString(13, horarioEntEmp);
        statement.setString(14, horarioSalEmp);
        statement.setString(15, nssEmpSupervisa);
        statement.setString(16, idJefe);
        statement.setString(17, idEmp);

        int rowsUpdated = statement.executeUpdate();

        if (rowsUpdated > 0) {
            System.out.println("Los valores del empleado se han modificado correctamente.");
        } else {
            System.out.println("No se encontró ningún empleado con el ID especificado.");
        }

        desconectar();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Error de SQL: " + ex.getMessage());
    }
}
    
    // TABLA JEFE
    public void altaJefe(String idJefe,String nombre1Jefe,String nombre2Jefe,String apPatJefe,String apMatJefe
                        ,String calleJefe, String numJefe, String coloniaJefe, int cpJefe,String cdJefe,double salarioJefe)throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO jefe(idJefe,nombre1Jefe,"
                     + "nombre2Jefe,apPatJefe,apMatJefe,calleJefe,"
                     + "numJefe,coloniaJefe,cpJefe,cdJefe,salarioJefe) values (?,?,?,?,?,?,?,?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idJefe);
        pST.setString(2, nombre1Jefe);
        pST.setString(3, nombre2Jefe);
        pST.setString(4, apPatJefe);
        pST.setString(5, apMatJefe);
        pST.setString(6, calleJefe);
        pST.setString(7, numJefe);
        pST.setString(8, coloniaJefe);
        pST.setInt(9, cpJefe);
        pST.setString(10, cdJefe);
        pST.setDouble(11, salarioJefe);
       
        pST.executeUpdate();
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del jefe" + ex.toString());
    }
    desconectar();
    }
    public void mostrarJefe(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM jefe");
        
        Object[]arr= new Object[11];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getString(3);
            arr[3]=oRset.getString(4);
            arr[4]=oRset.getString(5);
            arr[5]=oRset.getString(6);
            arr[6]=oRset.getString(7);
            arr[7]=oRset.getString(8);
            arr[8]=oRset.getInt(9);
            arr[9]=oRset.getString(10);
            arr[10]=oRset.getDouble(11);
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    
    }
    
    // TABLA CLIENTE
    public void altaCliente(String idCte, String nomb1Cte,String nomb2Cte, String apPatCte,String apMatCte,String frecuenciaVisita, Double pagoCte, String estatusCte) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO Cliente (idCte,nomb1Cte,nomb2Cte,apPatCte,apMatCte, frecuenciaVisita, pagoCte, estatusCte ) values (?,?,?,?,?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idCte);
        pST.setString(2, nomb1Cte);
        pST.setString(3, nomb2Cte);
        pST.setString(4, apPatCte);
        pST.setString(5, apMatCte);
        pST.setString(6, frecuenciaVisita);
        pST.setDouble(7, pagoCte);
        pST.setString(8, estatusCte);
       
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del Cliente" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarCliente(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM Cliente"); //cambiar a empleado
        
        Object[]arr= new Object[8];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2); 
            arr[2]=oRset.getString(3);
            arr[3]=oRset.getString(4);  
            arr[4]=oRset.getString(5);
            arr[5]=oRset.getString(6);  
            arr[6]=oRset.getDouble(7);
            arr[7]=oRset.getString(8);  
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }   
    
   
    // TABLA DEPENDIENTE
    public void altaDependiente(String idEmp,String idDependiente,String nomb1Dep,
                                String nomb2Dep, String apPatDep,String apMatDep,
                                int diaDep, int mesDep,int añoDep) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO dependiente(idEmp,idDependiente,nomb1Dep,"
                     + "nomb2Dep,apPatDep,apMatDep,diaDep,mesDep,añoDep) values (?,?,?,?,?,?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setString(2, idDependiente);
        pST.setString(3, nomb1Dep);
        pST.setString(4, nomb2Dep);
        pST.setString(5, apPatDep);
        pST.setString(6, apMatDep);
        pST.setInt(7, diaDep);
        pST.setInt(8, mesDep);
        pST.setInt(9, añoDep);
       
        pST.executeUpdate();
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del dependiente" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarDependiente(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM dependiente");
        
        Object[]arr= new Object[9];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getString(3);
            arr[3]=oRset.getString(4);
            arr[4]=oRset.getString(5);
            arr[5]=oRset.getString(6);
            arr[6]=oRset.getInt(7);
            arr[7]=oRset.getInt(8);
            arr[8]=oRset.getInt(9);
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }

    }
    
    // TABLA BEBIDAS
    public void altaBebidas(String idBebida, String nombBeb,String tamañoBeb, Double precioBeb, int cantidadBeb) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO Bebidas (idBebida,nombBeb,tamañoBeb,precioBeb,cantidadBeb) values (?,?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idBebida);
        pST.setString(2, nombBeb);
        pST.setString(3, tamañoBeb);
        pST.setDouble(4, precioBeb);
        pST.setInt(5, cantidadBeb);
        
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "de las Bebidas" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarBebidas(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM Bebidas"); //cambiar a empleado
        
        Object[]arr= new Object[5];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);   
            arr[2]=oRset.getString(3); 
            arr[3]=oRset.getDouble(4);   
            arr[4]=oRset.getInt(5); 
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }   
    
    // TABLA CONCURSO 
    public void altaConcurso(String idConcurso, String premio,int cantBebidasCon, String idCliente) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO Concurso (idConcurso,premio,cantBebidasCon,idCliente) values (?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idConcurso);
        pST.setString(2, premio);
        pST.setInt(3, cantBebidasCon);
        pST.setString(4, idCliente);
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del concurso" + ex.toString());
    }
    desconectar();
    }
    
      public void mostrarconcurso(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM concurso"); //cambiar a empleado
        
        Object[]arr= new Object[4];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getInt(3);
            arr[3]=oRset.getString(4);    
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }  
    
    // TELEFONO_EMPLEADO
    public void altaTelefono_empleado(String idEmp, int telefonoEmp) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO Telefono_empleado (idEmp,telefonoEmp) values (?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setInt(2, telefonoEmp);
        
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del telefono_empleado" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarTelefonoempleado(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM telefono_empleado"); //cambiar a empleado
        
        Object[]arr= new Object[2];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getInt(2);     
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }   
    
    // TELEFONO_JEFE
     public void altaTelefono_jefe(String idJefe, int telefonoJefe) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO telefono_jefe (idJefe,telefonoJefe) values (?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idJefe);
        pST.setInt(2, telefonoJefe);
        
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del Telefono_jefe" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarTelefono_jefe(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM Telefono_jefe"); //cambiar a empleado
        
        Object[]arr= new Object[2];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getInt(2);   
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }   
    
    // EMPLEADO_CLIENTE
    public void altaempleado_cliente(String idEmp, String idCte) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO empleado_cliente (idEmp, idCte) values (?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setString(2, idCte);
        
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del empleado_cliente" + ex.toString());
    }
    desconectar();
    }
    public void mostrarempleado_cliente(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM empleado_cliente"); //cambiar a empleado
        
        Object[]arr= new Object[2];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);     
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    } 
    
    // CLIENTE_BEBIDAS
     public void altaCliente_bebidas(String idCte, String idBebida, int cantConsumo, String metodoPago) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO Cliente_bebidas (idCte,idBebida,cantConsumo,metodoPago) values (?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idCte);
        pST.setString(2, idBebida);
        pST.setInt(3, cantConsumo);
        pST.setString(4, metodoPago);
        
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del Cliente_bebidas" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarCliente_bebidas(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM Cliente_bebidas"); //cambiar a empleado
        
        Object[]arr= new Object[4];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getInt(3);
            arr[3]=oRset.getString(4);
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }
    
    // ALCOHOLICAS 
    public void altaAlc(String idBebida, String claveAlcoholica, String porcentajeAlc, String marcaAlc) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO alcoholicas(idBebida,claveAlcoholicas,porcentajeAlc,marcaAlc) values (?,?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idBebida);
        pST.setString(2, claveAlcoholica);
        pST.setString(3, porcentajeAlc);
        pST.setString(4, marcaAlc);
       
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "de las bebidas alcoholicas" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarAlc(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM alcoholicas"); //cambiar a empleado
        
        Object[]arr= new Object[4];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getString(3);
            arr[3]=oRset.getString(4);
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }   
    
    // NOALCOHOLICAS
    public void altaNA(String idBebida, String claveNoAlcoholicas,String marcaNoAlc) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO noalcoholicas(idBebida,claveNoAlcoholicas,marcaNoAlc) values (?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idBebida);
        pST.setString(2, claveNoAlcoholicas);
        pST.setString(3, marcaNoAlc);
       
        pST.executeUpdate();
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "de las bebidas no alcoholicas" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarNA(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM noalcoholicas");
        
        Object[]arr= new Object[3];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getString(3);
           
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }    
    }
    
    // ENTRETENIMIENTO 
    public void altaEnt(String idEmp, String claveEmpEnt, double salarioEnt) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO entretenimiento(idEmp,claveEmpEnt,salarioEnt) values (?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setString(2, claveEmpEnt);
        pST.setDouble(3, salarioEnt);
        
       
        pST.executeUpdate();
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "del entretenimiento" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarEnt(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM entretenimiento");
        
        Object[]arr= new Object[3];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getDouble(3);
  
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    
    }
    
    // SEGURIDAD
    public void altaSeguridad(String idEmp, String claveEmpSeg, Double salarioSeg) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO Cliente (idEmp,claveEmpSeg,salarioSeg) values (?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setString(2, claveEmpSeg);
        pST.setDouble(3, salarioSeg);
        
        pST.executeUpdate();
        
 
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "de la Seguridad" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarSeguridad(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM Seguridad"); //cambiar a empleado
        
        Object[]arr= new Object[3];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);   
            arr[2]=oRset.getInt(3); 
            
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    }

    // LIMPIEZA 
    public void altaL(String idEmp, String claveEmpLim, double salarioLim) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO limpieza(idEmp,claveEmpLim,salarioLim) values (?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setString(2, claveEmpLim);
        pST.setDouble(3, salarioLim);
        
       
        pST.executeUpdate();
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "de limpieza" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarLim(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM limpieza");
        
        Object[]arr= new Object[3];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getDouble(3);
  
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    
    }
    
    //MESEROS
    public void altaM(String idEmp, String claveEmpMes, double salarioMes) throws SQLException
    {
        conectar();
        
        String cad = "INSERT INTO meseros(idEmp,claveEmpMes,salarioMes) values (?,?,?)";
        
    try{
        PreparedStatement pST = oConexion.prepareStatement(cad);
        pST.setString(1, idEmp);
        pST.setString(2, claveEmpMes);
        pST.setDouble(3, salarioMes);
        
       
        pST.executeUpdate();
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error en los datos " + "de meseros" + ex.toString());
    }
    desconectar();
    }
    
    public void mostrarM(JTable tabla) throws SQLException{
    conectar();
    
    DefaultTableModel modelo = (DefaultTableModel)tabla.getModel();
    modelo.setRowCount(0);
    
    Statement oSt;
    try{
        oSt = (Statement)oConexion.createStatement();
        ResultSet oRset = oSt.executeQuery("SELECT * FROM meseros");
        
        Object[]arr= new Object[3];
        
        while(oRset.next()){
            arr[0]=oRset.getString(1);
            arr[1]=oRset.getString(2);
            arr[2]=oRset.getDouble(3);
  
            modelo.addRow(arr);
        }
        tabla.setModel(modelo);
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,"Error de SQL"+ex.toString());
    }
     
    
    }
    
    
}
