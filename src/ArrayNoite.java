//Trabalhando com Arrays:
//Array é uma lista. Exemplo:  lista de compras
//lista de tarefas, lista de pessoas etc


public class ArrayNoite{
    //criando o método principal
    public static void main(String[] args){

        //Criando o array:
        String [] nomes = new String[5];



        //Inserindo itens no array(lista):
        nomes[0] = "Ana";
        nomes[1] = "Pietra";
        nomes[2] = "Maria";
        nomes[3] = "Jorge";
        nomes[4] = "Paulo";

        //Listando os itens do Array:
        System.out.println("Lista de nomes:");


        //Usando o for para listar os nomes:
        for (int i = 0; i < nomes.length; i ++){
            System.out.println(nomes[i]);

        }

    }
}