package primeiraQuestao;

public class IngressoVip extends Ingresso {

    public IngressoVip(String nomeEvento,boolean ehMeia, float preco, int lote){
        super(nomeEvento,ehMeia,preco,lote);
    }

    @Override
    public float calcularReembolso() {
        if(!ehMeia && lote == 1) {
            reembolso = ((10/100f) * preco);
        }else{
            reembolso = ((6/100f) * preco);
        }
        return reembolso;
    }
    @Override
    public void mostrarInfo(){
        System.out.println("Evento:"+nomeEvento);
        System.out.println("Meia:"+ehMeia);
        System.out.println("Preço do Ingresso:"+preco);
        System.out.println("Lote:"+lote);
        System.out.println("Seu Reembolso:"+calcularReembolso());

    }
}
