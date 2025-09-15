public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private int velocidadeAtual;

    public Carro(){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = 0;
    }

    public Carro(String marca, String modelo, int ano){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = 0;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }

    public String getMarca(){
        return this.marca;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public String getModelo(){
        return this.modelo;
    }

    public void setAno(Integer ano){
        this.ano = ano;
    }

    public int getAno(){
        return this.ano;
    }

    public void setVelocidadeAtual(Integer velocidadeAtual){
        this.velocidadeAtual = 0;
    }

    public int getVelocidadeAtual(){
        return this.velocidadeAtual;
    }

    public void acelerar(int valor){
        if(valor > 0){
            this.velocidadeAtual += valor;
            System.out.println(this.modelo + " acelerou. Velocidade atual: " + this.velocidadeAtual + "km/h");
        }
    }

    public void freiar(int valor){
        if(valor > 0){
            this.velocidadeAtual -= valor;
            if (this.velocidadeAtual < 0){
                this.velocidadeAtual = 0;
            }
            System.out.println(this.modelo + " freiou. Velocidade atual: " + this.velocidadeAtual + "km/h");

        }
    }
}
