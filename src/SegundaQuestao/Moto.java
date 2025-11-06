package SegundaQuestao;

public class Moto  extends Veiculo {
    private int qtdCilindradas;

    public Moto(boolean ehMetalica, float vlrFabricacao, int qtdDisp, int qtdCilindradas) {
        super(ehMetalica, vlrFabricacao, qtdDisp);
        this.qtdCilindradas = qtdCilindradas;

    }
    @Override
    public float valorVenda() {
        float percentual = 0;

        if(qtdCilindradas < 500){
            if(ehMetalica == true){
                percentual = 11f;
            }else{
                percentual = 5f;
            }
        } else if (qtdCilindradas >= 500) {
            if(ehMetalica == true){
                percentual = 27f;
            }else{
                percentual = 25f;
            }
        }
        return (vlrFabricacao+(percentual/100 * vlrFabricacao));
    }
    public int getQtdCilindradas(){
        return qtdCilindradas;
    }
    public void setQtdCilindradas(int qtdCilindradas){
        this.qtdCilindradas = qtdCilindradas;
    }
    @Override
    public void mostrarInfo(){
        System.out.println("------ Moto ------");
        System.out.println("É metalico?"+ehMetalica);
        System.out.println("Valor fabricação:"+vlrFabricacao);
        System.out.println("Quantidade Disponivel:"+qtdDisp);
        System.out.println("Cilindradas da moto:"+qtdCilindradas);
        System.out.println("Valor Venda:"+valorVenda());
    }
}
