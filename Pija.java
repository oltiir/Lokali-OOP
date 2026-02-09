public class Pija extends Artikulli {
    
    private Tipi tipi;

    public Pija(String emri, double cmimi, Tipi tipi) throws EvenimentitException{
        super(emri, cmimi);
        this.tipi = tipi;
    }

    public Tipi getTipi() {
        return tipi;
    }
}
