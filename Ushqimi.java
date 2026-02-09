public class Ushqimi extends Artikulli {
    private boolean eshteVegetarian;

    public Ushqimi(String emri, double cmimi, boolean eshteVegetarian) throws EvenimentitException{
        super(emri, cmimi);
        this.eshteVegetarian = eshteVegetarian;
    }
}
