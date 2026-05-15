package DAO;

import DTO.VendedorDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class VendedorDAO {
    Connection con;
    PreparedStatement pstm;
    String sql;
    ResultSet rs;
    ArrayList<VendedorDTO> lista = new ArrayList<>();
    
    public void cadastrarVendedor(VendedorDTO objVendedorDTO){
        con = ConexaoDAO.conectaBD();
        sql = "insert into Vendedor(nome, endereco, nascimento, rg, cpf, salario) values (?, ?, ?, ?, ?, ?)";
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setString(1, objVendedorDTO.getNome());
            pstm.setString(2, objVendedorDTO.getEndereco());
            pstm.setString(3, objVendedorDTO.getNascimento());
            pstm.setString(4, objVendedorDTO.getRg());
            pstm.setString(5, objVendedorDTO.getCpf());
            pstm.setDouble(6, objVendedorDTO.getSalario());
                          
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Vendedor " + objVendedorDTO.getNome() + " cadastrado com sucesso!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "VendedorDAO cadastrar: " + e.getMessage());
        }
    }
    
    
    public ArrayList<VendedorDTO> pesquisarVendedor(){
        String sql = "select * from Vendedor;";

        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();
            
            while (rs.next()) {                
               VendedorDTO objVendedorDTO = new VendedorDTO();
               objVendedorDTO.setId(rs.getInt("id"));
               objVendedorDTO.setNome(rs.getString("nome"));
               objVendedorDTO.setEndereco(rs.getString("endereco"));
               objVendedorDTO.setNascimento(rs.getString("nascimento"));
               objVendedorDTO.setRg(rs.getString("rg"));
               objVendedorDTO.setCpf(rs.getString("cpf"));
               objVendedorDTO.setSalario(rs.getDouble("salario"));
               
               
               lista.add(objVendedorDTO);
            }
        
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "VendedorDAO pesquisar: " + erro.getMessage());
        }
        return lista;
    }

public void alterarVendedor(VendedorDTO objVendedorDTO){
        sql = "update Vendedor set nome = ?, endereco = ?, nascimento = ?, rg = ?, cpf = ? where id = ?";
        
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setString(1, objVendedorDTO.getNome());
            pstm.setString(2, objVendedorDTO.getEndereco());
            pstm.setString(3, objVendedorDTO.getNascimento());
            pstm.setString(4, objVendedorDTO.getRg());
            pstm.setString(5, objVendedorDTO.getCpf());
            pstm.setInt(6, objVendedorDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Vendedor alterado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "VendedorDAO alterar: " + e.getMessage());
        }
    }
    
    public void excluirVendedor(VendedorDTO objVendedorDTO){
        sql = "delete from Vendedor where id=?";
        con = ConexaoDAO.conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            pstm.setInt(1, objVendedorDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Vendedor " + objVendedorDTO.getNome() + " excluído com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "VendedorDAO excluir: " + e.getMessage());
        }
    }    
}
