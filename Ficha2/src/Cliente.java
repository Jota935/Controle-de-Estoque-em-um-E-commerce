public class Cliente implements Runnable{
    private int ID;
    private Estoque estoque;

    public Cliente(int ID, Estoque estoque){
        this.ID = ID;
        this.estoque = estoque;
    }

    @Override
    public void run() {
        boolean sucesso = estoque.comprarProduto();

        if (sucesso){
            System.out.println("Cliente " + ID + " teve sucesso na sua compra");
        }else {
            System.out.println("Cliente " + ID + " nao teve sucesso na sua compra. O produto nao esta no estoque");
        }
    }
}