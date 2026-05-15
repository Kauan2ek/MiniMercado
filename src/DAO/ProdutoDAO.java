/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.ProdutoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author kauan
 */
public class ProdutoDAO {
    Connection con;
    PreparedStatement pstm;
    String sql;
    ResultSet rs;
    ArrayList<ProdutoDTO> lista = new ArrayList<>();
    
    public void cadastrarProduto(ProdutoDTO objProdutoDTO){
        con = ConexaoDAO.conectaBD();
        sql = "insert into Produto(descricao, marca, fornecedor, validade, valor) values (?, ?, ?, ?, ?)";
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setString(1, objProdutoDTO.getDescricao());
            pstm.setString(2, objProdutoDTO.getMarca());
            pstm.setString(3, objProdutoDTO.getFornecedor());
            pstm.setString(4, objProdutoDTO.getValidade());
            pstm.setDouble(5, objProdutoDTO.getValor());
                          
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ProdutoDAO cadastrar: " + e.getMessage());
        }
    }
    
    public ArrayList<ProdutoDTO> pesquisarProduto(){
        sql = "select * from Produto;";

        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();
            
            while (rs.next()) {                
               ProdutoDTO objProdutoDTO = new ProdutoDTO();
               objProdutoDTO.setId(rs.getInt("id"));
               objProdutoDTO.setDescricao(rs.getString("descricao"));
               objProdutoDTO.setMarca(rs.getString("marca"));
               objProdutoDTO.setFornecedor(rs.getString("fornecedor"));
               objProdutoDTO.setValidade(rs.getString("validade"));
               objProdutoDTO.setValor(rs.getDouble("valor"));
               

               lista.add(objProdutoDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "ProdutoDAO pesquisar: " + erro.getMessage());
        }
        return lista;
    }
    
    public void alterarProduto(ProdutoDTO objProdutoDTO){
        sql = "update Produto set descricao = ?, marca = ?, fornecedor = ?, validade = ?, valor = ? where id = ?";
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setString(1, objProdutoDTO.getDescricao());
            pstm.setString(2, objProdutoDTO.getMarca());
            pstm.setString(3, objProdutoDTO.getFornecedor());
            pstm.setString(4, objProdutoDTO.getValidade());
            pstm.setDouble(5, objProdutoDTO.getValor());
            pstm.setInt(6, objProdutoDTO.getId());
            
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Produto alterada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ProdutoDAO alterar: " + e.getMessage());
        }
    }
    
    public void excluirProduto(ProdutoDTO objProdutoDTO){
        sql = "delete from Produto where id = ?";
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
         
            pstm.setInt(1, objProdutoDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Produto excluído com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ProdutoDAO alterar: " + e.getMessage());
        }
    }
}
