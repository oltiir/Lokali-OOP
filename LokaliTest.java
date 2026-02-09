public class LokaliTest{
	public static void main(String[]args){
		try{
			Lokali l = new Lokali("Villigj", 100);
			Evenimenti e = new Evenimenti("E123", l, 51);
			
			Ushqimi a1 = new Ushqimi("zaziki burger", 2.5, false);
			Ushqimi a2 = new Ushqimi("riga burger", 2.0, true);
			Pija a3 = new Pija("redbull green", 1.2, Tipi.FRESKUESE);
			Pija a4 = new Pija("white monster", 1.3, Tipi.FRESKUESE);
			Pija a5 = new Pija("smirnoff", 2.0, Tipi.ALKOOLIKE);
			
			e.shtoArtikull(a1);
			e.shtoArtikull(a2);
			e.shtoArtikull(a3);
			e.shtoArtikull(a4);
			e.shtoArtikull(a5);
			
			System.out.println("-------------------------");
			e.printo();
			System.out.println("-------------------------");
		}
		
		catch (EvenimentitException ex){
			System.out.println(ex.getMessage());
		}
		
	}
}