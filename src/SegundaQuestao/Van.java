package SegundaQuestao;

public class Van extends Veiculo {
    private int qtdAssentos;
    private float pesoSuportado;

    public int getQtdAssentos() {
        return qtdAssentos;
    }

    public void setQtdAssentos(int qtdAssentos) {
        this.qtdAssentos = qtdAssentos;
    }

    public float getPesoSuportado() {
        return pesoSuportado;
    }

    public void setPesoSuportado(float pesoSuportado) {
        this.pesoSuportado = pesoSuportado;
    }
    public Van(boolean ehMetalica, float vlrFabricacao, int qtdDisp, int qtdAssentos, float pesoSuportado){
        super(ehMetalica,vlrFabricacao,qtdDisp);
        this.qtdAssentos = qtdAssentos;
        this.pesoSuportado = pesoSuportado;
    }

    @Override
    public float valorVenda(){
        float percentual = 0;
        if(qtdAssentos < 7){
            if(pesoSuportado < 1000){
                percentual = 12f;
            }else{
                percentual = 19f;
            }
        }else if(qtdAssentos > 7){
            if(pesoSuportado < 1000){
                percentual = 35f;
            }else{
                percentual = 47f;
            }
        }
        return (vlrFabricacao+(percentual/100 * vlrFabricacao));
    }

    @Override
    public void mostrarInfo(){
        System.out.println("------ Van ------");
        System.out.println("É metalico?"+ehMetalica);
        System.out.println("Valor fabricação:"+vlrFabricacao);
        System.out.println("Quantidade Disponivel:"+qtdDisp);
        System.out.println("Numero de assentos da van:"+qtdAssentos);
        System.out.println("Peso Suportado pela van:"+pesoSuportado);
        System.out.println("Valor Venda:"+valorVenda());

    }

}


