package maANTDRON2K25.maPkHormiga;

public abstract class maAlimento {
boolean trueOrFalse;
    public boolean isTrueOrFalse() {
    return trueOrFalse;
}
public void setTrueOrFalse(boolean trueOrFalse) {
    this.trueOrFalse = false;
    if(trueOrFalse==true){
        this.trueOrFalse = true;
    }
}
    public maAlimento(boolean trueOrFalse) {
        setTrueOrFalse(trueOrFalse);
        


    }
}
