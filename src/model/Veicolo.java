public class Veicolo{
    //attributi
    private String targa;
    private String marca;
    private int annoImmatricolazione;
    private double costoGiornaliero;
    //costruttore
    public Veicolo(String targa, String marca, int annoImmatricolazione, double costoGiornaliero){
        this.targa = targa;
        this.marca = marca;
        this.annoImmatricolazione = annoImmatricolazione;
        this.costoGiornaliero = costoGiornaliero;
    }
    //getters
    public String getTarga(){
        return targa;
    }

    public String getMarca(){
        return marca;
    }
    public int getAnnoImmatricolazione(){
        return annoImmatricolazione;
    }

    public double getCostoGiornaliero(){
        return costoGiornaliero;
    }
    //calcolo costo giornaliero 
    public double calcolaCostoNoleggio(int giorni) {
        return costoGiornaliero * giorni;
    }
    //to string 
    @Override
    public String toString() {
        return "Veicolo : targa=" + targa + ", marca=" + marca +", annoImmatricolazione=" + annoImmatricolazione + ", costoGiornaliero=" + costoGiornaliero ;
    }

}