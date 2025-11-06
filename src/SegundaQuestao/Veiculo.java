package SegundaQuestao;

public abstract class Veiculo {
    protected boolean ehMetalica;
    protected float vlrFabricacao;
    protected int qtdDisp;

    public Veiculo(boolean ehMetalica, float vlrFabricacao, int qtdDisp){
        this.ehMetalica = ehMetalica;
        this.vlrFabricacao = vlrFabricacao;
        this.qtdDisp = qtdDisp;
    }
    public abstract float valorVenda();

    public boolean isEhMetalica() {
        return ehMetalica;
    }

    public void setEhMetalica(boolean ehMetalica) {
        this.ehMetalica = ehMetalica;
    }

    public float getVlrFabricacao() {
        return vlrFabricacao;
    }

    public void setVlrFabricacao(float vlrFabricacao) {
        this.vlrFabricacao = vlrFabricacao;
    }

    public int getQtdDisp() {
        return qtdDisp;
    }

    public void setQtdDisp(int qtdDisp) {
        this.qtdDisp = qtdDisp;
    }
    public float valorSeguro(){
        return (5/100f * valorVenda());
    }

    public abstract void mostrarInfo();

}
