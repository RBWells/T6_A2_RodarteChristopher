public class AlgoritmosDeBusqueda {
    private long machetazosBinarios;
    private long pasadasHash;
    private long comparacionesHash;
    public long getMachetazosBinarios() {
        return machetazosBinarios;
    }
    public void setMachetazosBinarios(long machetazosBinarios) {
        this.machetazosBinarios = machetazosBinarios;
    }
    public long getPasadasHash() {
        return pasadasHash;
    }
    public void setPasadasHash(long pasadasHash) {
        this.pasadasHash = pasadasHash;
    }
    public long getComparacionesHash() {
        return comparacionesHash;
    }
    public void setComparacionesHash(long comparacionesHash) {
        this.comparacionesHash = comparacionesHash;
    }

    public int binarySearch(int[] array, int dataFind){
        machetazosBinarios=0;
        
        int inicio=0;
        int size=array.length -1;
        int middle;

        while (inicio <= size) {
            machetazosBinarios++;
            middle=(inicio+size)/2;

            if (array[middle]== dataFind) {
                return middle;
            }else if(array[middle] > dataFind){size=middle -1;}
            else{inicio=middle+1;}
        }
        return -1;
    }
     public int hashFunctionSearch(int[] array, int dataFind){
        pasadasHash=0;
        comparacionesHash=0;

        int tamaño=array.length;

        int capacidad=tamaño*2+1;
        int[] tablaHash=new int[capacidad];
        int[] posiciones=new int[capacidad];

        for (int i = 0; i < capacidad; i++) {
            pasadasHash++;
            tablaHash[i]=-1;
        }
        for (int i = 0; i < tamaño; i++) {
            pasadasHash++;

            int posicion=array[i]%capacidad;

            while (true) {
                comparacionesHash++;
                if (tablaHash[posicion]==-1) {
                    break;
                }
                comparacionesHash++;

                if (tablaHash[posicion]== array[i]) {
                    break;
                }
                posicion=(posicion+1)%capacidad;
                pasadasHash++;
            }
            if (tablaHash[posicion]==-1) {
                tablaHash[posicion]=array[i];
                posiciones[posicion]=i;
            }
        }
        int posicion=dataFind%capacidad;
        int inicio=posicion;

        while (true) {
            pasadasHash++;
            comparacionesHash++;

            if (tablaHash[posicion]==-1) {
                break;
            }
            comparacionesHash++;

            if (tablaHash[posicion]==dataFind) {
                return posiciones[posicion];
            }

            posicion=(posicion+1)%capacidad;

            if (posicion==inicio) {
                break;
            }
        }
        return -1;
    }

     public void OrdenamientoShellSort(int[] array) {
        int saltos = array.length / 2;
        while (saltos > 0) {
            for (int i = saltos; i < array.length; i++) {
                int aux = array[i];
                int j = i;
                while (j >= saltos && array[j - saltos] > aux) {
                    array[j] = array[j - saltos];
                    j = j - saltos;
                }
                array[j] = aux;
            }
            saltos = saltos / 2;
        }
    }
}
