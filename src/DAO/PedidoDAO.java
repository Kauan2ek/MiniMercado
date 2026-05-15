/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.PedidoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author kauan
 */
public class PedidoDAO {
    Connection con;
    PreparedStatement pstm;
    String sql;
    ResultSet rs;
    ArrayList<PedidoDTO> lista = new ArrayList<>();
    
    public void cadastrarPedido(PedidoDTO objPedidoDTO){
        con = ConexaoDAO.conectaBD();
        sql = "insert into Pedido (cod_produto, cod_vendedor, cod_cliente, valor, data) values (?, ?, ?, ?, ?)";
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setInt(1, objPedidoDTO.getProduto());
            pstm.setInt(2, objPedidoDTO.getVendedor());
            pstm.setInt(3, objPedidoDTO.getCliente());
            pstm.setDouble(4, objPedidoDTO.getValor());
            pstm.setString(5, objPedidoDTO.getData());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Pedido cadastrado com sucesso!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "PedidoDAO cadastrar: " + e.getMessage());
        }
    }
    
    public ArrayList<PedidoDTO> pesquisarPedido(){
        String sql = "select * from Pedido;";

        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();
            
            while (rs.next()) {                
               PedidoDTO objPedidoDTO = new PedidoDTO();
               objPedidoDTO.setId(rs.getInt("id"));
               objPedidoDTO.setProduto(rs.getInt("cod_produto"));
               objPedidoDTO.setVendedor(rs.getInt("cod_vendedor"));
               objPedidoDTO.setCliente(rs.getInt("cod_cliente"));
               objPedidoDTO.setValor(rs.getDouble("valor"));
               objPedidoDTO.setData(rs.getString("data"));
               
               lista.add(objPedidoDTO);
            }
            
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "PedidoDAO pesquisar: " + erro.getMessage());
        }
        return lista;
    }
    
    public void alterarPedido(PedidoDTO objPedidoDTO){
        sql = "update Pedido set cod_produto = ?, cod_vendedor = ?, cod_cliente = ?, valor = ?, data = ? where id = ?";
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setInt(1, objPedidoDTO.getProduto());
            pstm.setInt(2, objPedidoDTO.getVendedor());
            pstm.setInt(3, objPedidoDTO.getCliente());
            pstm.setDouble(4, objPedidoDTO.getValor());
            pstm.setString(5, objPedidoDTO.getData());
            pstm.setInt(6, objPedidoDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Entrega alterada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "EntregaDAO alterar: " + e.getMessage());
        }
    }
    
    public void excluirPedido(PedidoDTO objPedidoDTO){
        sql = "delete from Pedido where id = ?";
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
         
            pstm.setInt(1, objPedidoDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Pedido excluído com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "PedidoDAO alterar: " + e.getMessage());
        }
    }
    
    
    
}
