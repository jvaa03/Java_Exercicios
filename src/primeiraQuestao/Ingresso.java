package primeiraQuestao;

public abstract class Ingresso {
    protected boolean ehMeia;
    protected String nomeEvento;
    protected float preco;
    protected int lote;
    protected float reembolso;

    public abstract float calcularReembolso();
    public abstract void mostrarInfo();

    public float getReembolso() {
        return reembolso;
    }

    public void setReembolso(float reembolso) {
        this.reembolso = reembolso;
    }

    public boolean isEhMeia() {
        return ehMeia;
    }

    public void setEhMeia(boolean ehMeia) {
        this.ehMeia = ehMeia;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }
    public Ingresso(String nomeEvento,boolean ehMeia, float preco, int lote){
        this.nomeEvento = nomeEvento;
        this.ehMeia = ehMeia;
        this.preco = preco;
        this.lote = lote;
    }
}
