public abstract class Artikulli {
    protected final String emri;
    protected double cmimi;

    public Artikulli(String emri, double cmimi) throws EvenimentitException{
        if(emri == null || emri.trim().isEmpty()){
			throw new EvenimentitException("sbon emri me kan null");
		}
		this.emri = emri;
		
		if(cmimi < 0){
			throw new EvenimentitException("cmimi sban me kan negativ!");
		}
		this.cmimi = cmimi;
    }

    public String getEmri() { 
		return emri; 
	}
    public double getCmimi() { 
		return cmimi; 
	}

    public void setCmimi(double cmimi) throws EvenimentitException{
        if(cmimi < 0){
			throw new EvenimentitException("Cmimi sbon me kan negativ!");
		}
		this.cmimi = cmimi;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Artikulli a) {
            return this.emri.equalsIgnoreCase(a.emri);
        }
        return false;
    }

    public String toString() {
        return this.getClass().getSimpleName() + " " + emri + ": " + cmimi;
    }
}
