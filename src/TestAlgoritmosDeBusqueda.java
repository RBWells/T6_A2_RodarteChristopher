import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class TestAlgoritmosDeBusqueda {
    public static void main(String[] args) throws Exception {
        Scanner nrg=new Scanner(System.in);
        Random thegrefg=new Random();

        AlgoritmosDeBusqueda search=new AlgoritmosDeBusqueda();

          int[] nums=new int[100];

        for (int i = 0; i < nums.length; i++) {
            nums[i]=thegrefg.nextInt(101);
        }

        int ops;
        int data;

        do {
            System.out.println("=== MENU DE BUSQUEDA ===");
            System.out.println("1. Vector Original");
            System.out.println("2. Busqueda binaria");
            System.out.println("3. Busqueda mediante funciones hash");
            System.out.println("0. Salir...");
            ops=nrg.nextInt();

            switch (ops) {
                case 1:
                    System.out.println("VECTOR: ");
                    System.out.println(Arrays.toString(nums));
                    break;
                case 2:
                    System.out.println("Ingresa el numero a buscar: ");
                    data=nrg.nextInt();

                    long tinicio=System.nanoTime();
                    int[] copyArray=Arrays.copyOf(nums, nums.length);
                    search.OrdenamientoShellSort(copyArray);

                    int posBinario=search.binarySearch(copyArray, data);
                    long tfin=System.nanoTime();

                    if (posBinario !=-1) {
                         System.out.println("Dato encontrado en la posicion: "+posBinario);
                    }else{
                        System.out.println("Dato no encontrado");
                    }
                    
                    System.out.println("Pasadas: "+search.getMachetazosBinarios());
                    System.out.println("Tiempo de ejecucion: "+(tfin-tinicio)+" nanosegundos");
                    break;
                case 3:
                    System.out.println("==Busqueda POR FUNCIONES HASH===");
                    System.out.println("Dime el numero que quieres buscar: ");
                    data=nrg.nextInt();

                    long tinicioh=System.nanoTime();
                    
                    int posHash=search.hashFunctionSearch(nums, data);

                    long tfinh=System.nanoTime();

                    if (posHash != -1) {
                        System.out.println("Dato encontrado en la posicion: "+posHash);
                    }else{
                        System.out.println("Dato no encontrado....");
                    }
                    System.out.println("Pasadas: "+search.getPasadasHash());
                    System.out.println("Comparaciones: "+search.getComparacionesHash());
                    System.out.println("Tiempo de ejecucion: "+(tfinh-tinicioh)+ "Nanosegundos");
                    break;
                default:
                    System.out.println("Opsion incorrecta...");
                    break;
            }
            
        } while (ops!=0);
        nrg.close();
    }
}
