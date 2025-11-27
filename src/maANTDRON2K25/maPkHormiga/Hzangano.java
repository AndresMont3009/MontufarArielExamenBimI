package maANTDRON2K25.maPkHormiga;

public class Hzangano extends maAlimento implements maIHormiga  {

    

    public Hzangano(boolean comidatrueOrFalse) {
        super(comidatrueOrFalse);
        if(comidatrueOrFalse){
            System.out.println("Hzangano comidito");
        } else {
            System.out.println("Hzangano no comio ");
        }
        
    }

    @Override
    public boolean comer(boolean alimento) {
        
        if(alimento){
            System.out.println("El Hzangano está vivo.");
            return true;
        } else {
            System.out.println("El HZangano está muerto.");
            return false;
        }
    }
    
}
