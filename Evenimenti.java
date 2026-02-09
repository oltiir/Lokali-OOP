import java.util.ArrayList;
import java.util.List;

public class Evenimenti {
    private String shifra;
    private Lokali lokali;
    private int nrMysafir;
    private List<Artikulli> artikujt;

    public Evenimenti(String shifra, Lokali lokali, int nrMysafir) throws EvenimentitException{
        if(shifra == null || shifra.trim().isEmpty()){
			throw new EvenimentitException("Shifra nuk mund te jete e zbrazet");
		}
		this.shifra = shifra;
		if(lokali == null){
			throw new EvenimentitException("Lokali nuk mund te jete null");
		}
		this.lokali = lokali;
		if(nrMysafir < lokali.getKapaciteti()/2){
			throw new EvenimentitException("numer me i madh");
		}
		this.nrMysafir = nrMysafir;
		artikujt = new ArrayList<>();
    }

    public void shtoArtikull(Artikulli a) {
        if (a != null && !artikujt.contains(a)) {
            artikujt.add(a);
        }
    }

    public double kalkuloCmimin() {
        double totali = 0;
        boolean vetemFreskuese = true;

        for (int i = 0; i < artikujt.size(); i++) {
            Artikulli a = artikujt.get(i);
            totali += a.getCmimi() * nrMysafir;

            if (a instanceof Pija p) {
                if (p.getTipi() != Tipi.FRESKUESE) {
                    vetemFreskuese = false;
                }
            } else {
                vetemFreskuese = false;
            }
        }

        if (!artikujt.isEmpty() && vetemFreskuese) {
            totali *= 0.9;
        }

        return totali;
    }

    public void printo() {
        System.out.println(shifra + " - " + lokali.getEmri() + ": " + nrMysafir);
        for (int i = 0; i < artikujt.size(); i++) {
            System.out.println(artikujt.get(i));
        }
        System.out.println("Totali: " + kalkuloCmimin());
    }
}
