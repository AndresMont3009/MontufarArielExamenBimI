package maANTDRON2K25.maPkAntCiberDron;

public class maAntCiberDron implements maIIA {
    
    @Override
    public boolean buscar(String TA) {
        int state = 0; // q0
        for (int i = 0; i < TA.length(); i++) {
            char ch = TA.charAt(i);
            switch (state) {
                case 0: // q0
                    state = (ch == 'a') ? 1 : 6; break;
                case 1: // q1
                    state = (ch == 'b') ? 2 : 6; break;
                case 2: // q2
                    state = (ch == 'c') ? 3 : 6; break;
                case 3: // q3
                    state = (ch == 'd') ? 4 : 6; break;
                case 4: // q4
                    state = (ch == 'd') ? 5 : 6; break;
                case 5: // q5
                    state = 6; break;
                case 6: // qE (trampa)
                    state = 6; break;
            }
        }
        // Acepta si termina en q4 tras 4 símbolos, o en q5 tras 5 símbolos
        return (state == 4 && TA.length() == 4) || (state == 5 && TA.length() == 5);
    }

    /*Refactorizar
    public boolean estallar(boolean aceptacion) {
        if(aceptacion) {
            System.out.println("Tropas neutralizadas");
            return true;
        } else {
            System.out.println("CiberDron fallo");
            return false;
        }
    }
    */
}
