public class Lokali {
    private final String emri;
    private int kapaciteti;

    public Lokali(String emri, int kapaciteti) throws EvenimentitException{
        if (emri == null || emri.trim().isEmpty()) {
            throw new EvenimentitException("Emri i lokalit sbon me kan null");
        }
		this.emri = emri;

        if(kapaciteti <= 20){
			throw new EvenimentitException("Kapaciteti duhet me kan mbi 20");
		}
		this.kapaciteti = kapaciteti;
    }

    public String getEmri() { return emri; }
    public int getKapaciteti() { return kapaciteti; }

    public void setKapaciteti(int kapaciteti) throws EvenimentitException{
        if(kapaciteti <= 20){
			throw new EvenimentitException("Kapaciteti duhet me kan mbi 20");
		}
		this.kapaciteti = kapaciteti;
    }
}
