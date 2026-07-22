public class Racunalo {

    private String nazivProcesora;
    private int RAM;
    private int tvrdiDisk;
    private boolean upaljeno;
    private String nazivPrograma;


    public Racunalo(String nazivProcesora, int RAM, int tvrdiDisk, String nazivPrograma, boolean upaljeno) {
        this.nazivProcesora = nazivProcesora;
        this.RAM = RAM;
        this.tvrdiDisk = tvrdiDisk;
        this.upaljeno = false;
        this.nazivPrograma = nazivPrograma;
    }
    public String getinstalacijaPrograma(){
        return this.nazivPrograma;
    }
    public void setinstalacijaprograma(String nazivPrograma){
        this.nazivPrograma = nazivPrograma;
    }

    public String getnazivProcesora() {
        return this.nazivProcesora;
    }

    public void setnazivProcesora(String nazivProcesora) {
        this.nazivProcesora = nazivProcesora;
    }

    public int getRAM() {
        return this.RAM;
    }

    public void setRAM(int RAM) {
        this.RAM = RAM;
    }

    public int gettvrdiDisk() {
        return this.tvrdiDisk;
    }

    public void settvrdiDisk(int tvrdiDisk) {
        this.tvrdiDisk = tvrdiDisk;
    }

    public boolean isUpaljeno(){
        return this.upaljeno;
    }
    public void upali() {
        if (upaljeno) {
            System.out.println("Racunalo se ne moze upaliti jer je vec upaljeno!");
        }else {
            upaljeno = true;
            System.out.println("Racunalo se pali...");
        }
        }
        public void ugasi (){
        if(!upaljeno){
            System.out.println("Racunalo se ne moze ugasiti jer je vec ugaseno!");
        }else {
            upaljeno = false;
            System.out.println("Racunalo se gasi...");
        }
        }
        public void instalacijaPrograma(String nazivPrograma){

        if(!upaljeno){

            System.out.println("Racunalo je ugaseno, instalacija programa  " + nazivPrograma + " nije moguca!");

        }else {
        System.out.println("Pokrećem instalaciju programa: " + nazivPrograma);
        System.out.println("Instalacija u tijeku...");

        System.out.println("Program '" + nazivPrograma + "' uspješno instaliran.");
    }
}
    }




