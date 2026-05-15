package DAO;

import DTO.EntregaDTO;
import DAO.FKDAO;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;

public class EntregaDAO {
    String sql;
    Connection con;
    PreparedStatement pstm;
    ResultSet rs;
    ArrayList<EntregaDTO> lista = new ArrayList<>();
    
    public void cadastrarEntrega(EntregaDTO objEntregaDTO){       
        con = ConexaoDAO.conectaBD();
        sql = "Insert into Entrega (cod_pedido, cod_entregador, data, observacao) values (?, ?, ?, ?)";
        //String codigo, String campo, String tabela1, String tabela2, String escolhido
        try {
            pstm = con.prepareStatement(sql);
            pstm.setInt(1, objEntregaDTO.getPedido());
            pstm.setInt(2, objEntregaDTO.getEntregador());
            pstm.setString(3, objEntregaDTO.getData());
            pstm.setString(4, objEntregaDTO.getObservacao());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Entrega cadastrada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "EntregaDAO cadastrar: " + e.getMessage());
        }        
    }
    
    public ArrayList<EntregaDTO> pesquisarEntrega(){
        sql = "select * from Entrega;";

        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();
            
            while (rs.next()) {                
               EntregaDTO objEntregaDTO = new EntregaDTO();
               objEntregaDTO.setId(rs.getInt("id"));
               objEntregaDTO.setPedido(rs.getInt("cod_pedido"));
               objEntregaDTO.setEntregador(rs.getInt("cod_entregador"));
               objEntregaDTO.setData(rs.getString("Data"));
               objEntregaDTO.setObservacao(rs.getString("observacao"));
               
               
               
               lista.add(objEntregaDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "EntregaDAO pesquisar: " + erro.getMessage());
        }
        return lista;
    }
    
    public void alterarEntrega(EntregaDTO objEntregaDTO){
        sql = "update Entrega set cod_pedido = ?, cod_entregador = ?, data = ?, observacao = ? where id = ?";
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            
            pstm.setInt(1, objEntregaDTO.getPedido());
            pstm.setInt(2, objEntregaDTO.getEntregador());
            pstm.setString(3, objEntregaDTO.getData());
            pstm.setString(4, objEntregaDTO.getObservacao());
            pstm.setInt(5, objEntregaDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Entrega alterada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "EntregaDAO alterar: " + e.getMessage());
        }
    }
    
    public void excluirEntrega(EntregaDTO objEntregaDTO){
        sql = "delete from Entrega where id = ?";
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
         
            pstm.setInt(1, objEntregaDTO.getId());
            
            pstm.execute();
            pstm.close();
            
            JOptionPane.showMessageDialog(null, "Entrega excluída com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "EntregaDAO alterar: " + e.getMessage());
        }
    }
    
    
}
