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
}
