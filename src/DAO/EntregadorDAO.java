/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.EntregadorDTO;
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
public class EntregadorDAO {

    Connection con;
    PreparedStatement pstm;
    String sql;
    ResultSet rs;
    ArrayList<EntregadorDTO> lista = new ArrayList<>();

    public void cadastrarEntregador(EntregadorDTO objEntregadorDTO) {
        con = ConexaoDAO.conectaBD();
        sql = "insert into Entregador (nome, endereco, nascimento, rg, cpf) values (?, ?, ?, ?, ?)";

        try {
            pstm = con.prepareStatement(sql);

            pstm.setString(1, objEntregadorDTO.getNome());
            pstm.setString(2, objEntregadorDTO.getEndereco());
            pstm.setString(3, objEntregadorDTO.getNascimento());
            pstm.setString(4, objEntregadorDTO.getRg());
            pstm.setString(5, objEntregadorDTO.getCpf());

            pstm.execute();
            pstm.close();

            JOptionPane.showMessageDialog(null, "Entregador " + objEntregadorDTO.getNome() + " cadastrado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Entregador cadastrar: " + e.getMessage());
        }
    }

    public ArrayList<EntregadorDTO> pesquisarEntregador() {
        String sql = "select * from Entregador;";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                EntregadorDTO objEntregadorDTO = new EntregadorDTO();
                objEntregadorDTO.setId(rs.getInt("id"));
                objEntregadorDTO.setNome(rs.getString("nome"));
                objEntregadorDTO.setEndereco(rs.getString("endereco"));
                objEntregadorDTO.setNascimento(rs.getString("nascimento"));
                objEntregadorDTO.setRg(rs.getString("rg"));
                objEntregadorDTO.setCpf(rs.getString("cpf"));

                lista.add(objEntregadorDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "EntregadorDAO pesquisar: " + erro.getMessage());
        }
        return lista;
    }

    public void alterarEntregador(EntregadorDTO objEntregadorDTO) {
        sql = "update Entregador set nome = ?, endereco = ?, nascimento = ?, rg = ?, cpf = ? where id = ?";
        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);

            pstm.setString(1, objEntregadorDTO.getNome());
            pstm.setString(2, objEntregadorDTO.getEndereco());
            pstm.setString(3, objEntregadorDTO.getNascimento());
            pstm.setString(4, objEntregadorDTO.getRg());
            pstm.setString(5, objEntregadorDTO.getCpf());
            pstm.setInt(6, objEntregadorDTO.getId());

            pstm.execute();
            pstm.close();

            JOptionPane.showMessageDialog(null, "Entregador alterado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "EntregadorDAO alterar: " + e.getMessage());
        }
    }

    public void excluirEntregador(EntregadorDTO objEntregadorDTO) {
        sql = "delete from Entregador where id = ?";
        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);

            pstm.setInt(1, objEntregadorDTO.getId());

            pstm.execute();
            pstm.close();

            JOptionPane.showMessageDialog(null, "Entregador excluída com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "EntregadorDAO alterar: " + e.getMessage());
        }
    }
}
