package SegundaQuestao;

public class Carro extends Veiculo {
    private int numPortas;
    private boolean ehAutomatico;


    @Override
    public float valorVenda() {
        float percentual = 0;

        if(numPortas == 2){
            if(ehAutomatico == true){
                percentual = 35f;
            }else{
                percentual = 17f;
            }
        } else if (numPortas == 4) {
            if(ehAutomatico == true){
                percentual = 55f;
            }else{
                percentual = 31f;
            }
        }
        return (vlrFabricacao+(percentual/100 * vlrFabricacao));
        }



    public Carro(boolean ehMetalica, float vlrFabricacao, int qtdDisp, int numPortas, boolean ehAutomatico){
        super(ehMetalica,vlrFabricacao,qtdDisp);
        this.numPortas = numPortas;
        this.ehAutomatico = ehAutomatico;
    }
    public void setNumPortas(int numPortas){
        this.numPortas = numPortas;
    }
    public int getNumPortas(){
        return numPortas;
    }
    public void setEhAutomatico(boolean ehAutomatico){
        this.ehAutomatico = ehAutomatico;
    }
    public boolean getEhAutomatico(){
        return ehAutomatico;
    }
    @Override
    public void mostrarInfo(){
        System.out.println("------ Carro ------");
        System.out.println("É metalico?"+ehMetalica);
        System.out.println("Valor fabricação:"+vlrFabricacao);
        System.out.println("Quantidade Disponivel:"+qtdDisp);
        System.out.println("Numero de portas do carro:"+numPortas);
        System.out.println("É automático:"+ehAutomatico);
        System.out.println("Valor Venda:"+valorVenda());

    }
}

