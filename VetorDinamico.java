public class VetorDinamico {
    private int quantidade;
    private int capacidade;
    private int [] elementos;

    public VetorDinamico(){
        quantidade = 0;
        capacidade = 4;
        elementos = new int[capacidade];
    }

    public void adicionar(int e){
       if(estaCheio()){
            aumentarCapacidade();
       }
        elementos[quantidade] = e;
        quantidade++;
    }


    public boolean estaVazio(){
        return quantidade == 0;
    }

    public void aumentarCapacidade(){
        var novo = new int[capacidade*2];
        for(int i = 0; i<quantidade; i++){
            novo[i] = elementos[i];
        }
        elementos = novo;
        capacidade = capacidade *2;
    }

    public boolean estaCheio(){
        return quantidade == capacidade;
    }

     @Override
     public String toString(){
        var sb = new StringBuilder("");
        sb.append("Qtde: ").append(quantidade).append("\n").append("Cap: ").append(capacidade);
        if(!estaVazio()){
            sb.append("\n");
            for(int i = 0; i<quantidade; i++){
                sb.append (elementos[i]).append(" ");
            }
        }
        return sb.toString();
     }


     
}
