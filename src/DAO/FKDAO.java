package DAO;

import DTO.ClienteDTO;
import DTO.EntregadorDTO;
import DTO.PedidoDTO;
import DTO.ProdutoDTO;
import DTO.VendedorDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class FKDAO {

    Connection con;
    PreparedStatement pstm;
    String sql;
    ResultSet rs;
    ArrayList<PedidoDTO> lista = new ArrayList<>();
    ArrayList<ProdutoDTO> listaProduto = new ArrayList<>();
    ArrayList<VendedorDTO> listaVendedor = new ArrayList<>();
    ArrayList<ClienteDTO> listaCliente = new ArrayList<>();
    ArrayList<PedidoDTO> listaPedido = new ArrayList<>();
    ArrayList<EntregadorDTO> listaEntregador = new ArrayList<>();
    String retorno = "";

    public ArrayList<ProdutoDTO> pesquisarCbxProduto() {
        String sql = "select * from Produto;";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                ProdutoDTO objProdutoDTO = new ProdutoDTO();

                objProdutoDTO.setDescricao(rs.getString("descricao"));
                objProdutoDTO.setId(rs.getInt("id"));

                listaProduto.add(objProdutoDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO cbxCliente: " + erro.getMessage());
        }
        return listaProduto;
    }

    public ArrayList<VendedorDTO> pesquisarCbxVendedor() {
        String sql = "select * from Vendedor;";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                VendedorDTO objVendedorDTO = new VendedorDTO();

                objVendedorDTO.setNome(rs.getString("nome"));
                objVendedorDTO.setId(rs.getInt("id"));

                listaVendedor.add(objVendedorDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO cbxVendedor: " + erro.getMessage());
        }
        return listaVendedor;
    }

    public ArrayList<ClienteDTO> pesquisarCbxCliente() {
        String sql = "select * from Cliente;";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                ClienteDTO objClienteDTO = new ClienteDTO();

                objClienteDTO.setNome(rs.getString("nome"));
                objClienteDTO.setId(rs.getInt("id"));

                listaCliente.add(objClienteDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO cbxCliente: " + erro.getMessage());
        }
        return listaCliente;
    }

    public ArrayList<PedidoDTO> pesquisarCbxPedido() {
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

                listaPedido.add(objPedidoDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO cbxPedido: " + erro.getMessage());
        }
        return listaPedido;
    }

    public ArrayList<EntregadorDTO> pesquisarCbxEntregador() {
        String sql = "select * from Entregador;";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                EntregadorDTO objEntregadorDTO = new EntregadorDTO();

                objEntregadorDTO.setNome(rs.getString("nome"));
                objEntregadorDTO.setId(rs.getInt("id"));

                listaEntregador.add(objEntregadorDTO);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO cbxEntregador: " + erro.getMessage());
        }
        return listaEntregador;
    }

    /*public int getCodigo(String codigo, String tabela1, String tabela2, String campo, String escolhido){
        sql = "select ? from ? where ? = (select id from ? where ? = '?')";
        
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            pstm.setString(1, codigo);
            pstm.setString(2, tabela1);
            pstm.setString(3, codigo);
            pstm.setString(4, tabela2);
            pstm.setString(5, campo);
            pstm.setString(6, escolhido);
            
            rs = pstm.executeQuery();
            
            return rs.getInt(codigo);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "getCodigo: " + e.getMessage());
        }
        JOptionPane.showMessageDialog(null, pstm.toString());
        return 0;
    }
    
    public int getCodigo(String codigo, String tabela1, String tabela2, String campo, int escolhido){
        sql = "select ? from ? where ? = (select id from ? where ? = ?)";
        
        con = new ConexaoDAO().conectaBD();
        
        try {
            pstm = con.prepareStatement(sql);
            pstm.setString(1, codigo);
            pstm.setString(2, tabela1);
            pstm.setString(3, codigo);
            pstm.setString(4, tabela2);
            pstm.setString(5, campo);
            pstm.setInt(6, escolhido);
            
            rs = pstm.executeQuery();
            
            return rs.getInt(codigo);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "getCodigo: " + e.getMessage());
        }
        JOptionPane.showMessageDialog(null, pstm.toString());
        return 0;
    }*/
    public String pesquisarProdutoPedidoPesquisar(int cod) {
        String sql = "select descricao from Produto where id = " + cod + ";";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);

            rs = pstm.executeQuery();

            if (rs.next()) {
                retorno = rs.getString("descricao");
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO pesquisarProdutoPedidoPesquisar: " + erro.getMessage());
        }

        return retorno;
    }

    public String pesquisarVendedorPedidoPesquisar(int cod) {
        String sql = "select nome from Vendedor where id = " + cod + ";";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);

            rs = pstm.executeQuery();

            if (rs.next()) {
                retorno = rs.getString("nome");
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO pesquisarVendedorPedidoPesquisar: " + erro.getMessage());
        }

        return retorno;
    }
    
    public String pesquisarClientePedidoPesquisar(int cod) {
        String sql = "select nome from Cliente where id = " + cod + ";";

        con = new ConexaoDAO().conectaBD();

        try {
            pstm = con.prepareStatement(sql);

            rs = pstm.executeQuery();

            if (rs.next()) {
                retorno = rs.getString("nome");
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "FKDAO pesquisarClientePedidoPesquisar: " + erro.getMessage());
        }

        return retorno;
    }

}
