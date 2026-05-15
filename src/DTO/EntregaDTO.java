package DTO;

public class EntregaDTO {
    private int id, pedido, entregador;
    private String data, observacao;

    public int getEntregador() {
        return entregador;
    }

    public void setEntregador(int entregador) {
        this.entregador = entregador;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPedido() {
        return pedido;
    }

    public void setPedido(int pedido) {
        this.pedido = pedido;
    }


    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
    
    
}
