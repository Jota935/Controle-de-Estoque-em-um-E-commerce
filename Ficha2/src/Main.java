//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args){
        Estoque estoque = new Estoque(20);
        Thread[] clientes = new Thread[25];

        for (int i = 0; i < clientes.length; i++){
            clientes[i] = new Thread(new Cliente(i + 1, estoque));
        }

        for(Thread t: clientes){
            t.start();
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for (Thread t: clientes){
            try{
                t.join();
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }

        System.out.println("Quantidade de estoque: " + estoque.getQuantidate());
    }
}