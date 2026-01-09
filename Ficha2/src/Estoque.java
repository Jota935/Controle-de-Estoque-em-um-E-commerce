public class Estoque {
    private int quantidate;

    public Estoque(int quantidate){
        this.quantidate = quantidate;
    }

    public boolean comprarProduto(){
        if (quantidate > 0){
            quantidate--;
            return true;
        }else{
            return false;
        }
    }

    public int getQuantidate(){
        return quantidate;
    }
}