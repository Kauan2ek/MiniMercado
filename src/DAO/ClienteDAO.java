package DAO;

import DTO.ClienteDTO;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.sql.ResultSet;

public class ClienteDAO {
    Connection con;
    PreparedStatement pstm;
    String sql;
    ResultSet rs;
    ArrayList<ClienteDTO> lista = new ArrayList<>();
    
    public void cadastrarCliente(ClienteDTO objClienteDTO){
        con = ConexaoDAO.conectaBD();
        sql = "insert into Cliente (nome, endereco, nascimento, rg, cpf) values (?, ?, ?, ?, ?)";
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setString(1, objClienteDTO.getNome());
            pstm.setString(2, objClienteDTO.getEndereco());
            pstm.setString(3, objClienteDTO.getNascimento());
            pstm.setString(4, objClienteDTO.getRg());
            pstm.setString(5, objClienteDTO.getCpf());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Cliente " + objClienteDTO.getNome() + " cadastrado com sucesso!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ClienteDAO cadastrar: " + e.getMessage());
        }
    }
    
    public ArrayList<ClienteDTO> pesquisarCliente(){
        sql = "select * from Cliente;";

        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();
            
            while (rs.next()) {                
               ClienteDTO objClienteDTO = new ClienteDTO();
               objClienteDTO.setId(rs.getInt("id"));
               objClienteDTO.setNome(rs.getString("nome"));
               objClienteDTO.setEndereco(rs.getString("endereco"));
               objClienteDTO.setNascimento(rs.getString("nascimento"));
               objClienteDTO.setRg(rs.getString("rg"));
               objClienteDTO.setCpf(rs.getString("cpf"));
               
               
               lista.add(objClienteDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "ClienteDAO pesquisar: " + erro.getMessage());
        }
        return lista;
    }
    
    public void alterarCliente(ClienteDTO objClienteDTO){
        sql = "update Cliente set nome = ?, endereco = ?, nascimento = ?, rg = ?, cpf = ? where id = ?";
        
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setString(1, objClienteDTO.getNome());
            pstm.setString(2, objClienteDTO.getEndereco());
            pstm.setString(3, objClienteDTO.getNascimento());
            pstm.setString(4, objClienteDTO.getRg());
            pstm.setString(5, objClienteDTO.getCpf());
            pstm.setInt(6, objClienteDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Cliente alterado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ClienteDAO alterar: " + e.getMessage());
        }
    }
    
    public void excluirCliente(ClienteDTO objClienteDTO){
        sql = "delete from Cliente where id=?";
        con = ConexaoDAO.conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            pstm.setInt(1, objClienteDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Cliente " + objClienteDTO.getNome() + " excluído com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ClienteDAO excluir: " + e.getMessage());
        }
    }
    
}
