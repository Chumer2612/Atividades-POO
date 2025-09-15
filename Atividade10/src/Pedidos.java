public class Pedidos {
    private Integer numero;
    private String data;
    private Float valorTotal;

    public Pedidos(Integer numero, String data, Float valorTotal){
        this.numero = numero;
        this.data = data;
        this.valorTotal = valorTotal;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setValorTotal(Float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Float getValorTotal() {
        return valorTotal;
    }

    void adicionarProduto(Produto p, Integer quantidade){
        valorTotal += p.getPrecoUnitario() * quantidade;
    }

}
