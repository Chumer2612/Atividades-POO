public class contaBancaria {
    private Integer numero;
    private String titular;
    private Double saldo;

    public void setNumero(Integer numero){
        this.numero = numero;
    }

    public Integer getNumero(){
        return this.numero;
    }

    public void setTitular(String titular){
        this.titular = titular;
    }

    public String getTitular(){
        return this.titular;
    }

    public void setSaldo(Double saldo){
        this.saldo = saldo;
    }

    public Double getSaldo(){
        return this.saldo;
    }

    public void depositar(int valor){
        if(valor > 0) {
          this.saldo += valor;
        }
        System.out.println(" Depositou em sua conta: R$" + valor + " Saldo Atual: R$" + this.saldo);
    }

    public void sacar(int valor){
        if(valor > 0 && valor < this.saldo){
            this.saldo -= valor;
            System.out.println(" Você sacou de sua conta: R$" + valor + " Saldo Atual: R$" + this.saldo);
        }
        else{
            System.out.println(" Não foi possivel saca o valor R$" + valor + " Saldo Atual R$: " + this.saldo);
            }
        }
    }


