public class computer{
    private String marca;
    private String processore;
    private int capacitaRAM;

    public int getCapacitaRAM() {
        return capacitaRAM;
    }
    public void setCapacitaRAM(int capacitaRAM) {
        this.capacitaRAM = capacitaRAM;
    }


    public String getMarca() {
        return marca;
    }       
    public void setMarca(String marca) {
        this.marca = marca;
    }


    public String getProcessore() {
        return processore;
    }
    public void setProcessore(String processore) {
        this.processore = processore;
    }

    public computer(String marca, String processore, int capacitaRAM  ){
        this.marca = marca;
        this.processore = processore;
        this.capacitaRAM = capacitaRAM;
    }

    public int compareTo(computer computer){
        return Integer.compare(this.capacitaRAM, computer.capacitaRAM);
    }

    @Override
    public String toString(){
        return /*"Marca: " + marca + ", Processore: " + processore + ", Capacità RAM: " +*/ capacitaRAM   + "GB di RAM";
    }
}