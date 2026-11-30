public class shield {
    private int lhoLv = 1;        // level ของโล่ (Lsh)
    private double lhoBaseDef;    // s

    public shield(double baseDefense,int lhoLv) {
        this.lhoBaseDef = baseDefense;
        this.lhoLv = lhoLv;
    }

    public double getlhoLv() {
        return lhoLv;
    }

    public void lholvUp() {
        System.out.println("lholvUp !!");
        lhoLv++;
    }

    // shield defense = s*(1+0.05*Lsh)
    public double getLDefense() {
        return lhoBaseDef * (1 + 0.05 * lhoLv);
    }

    public void  showLhostatus(){
        System.out.println("Lho lv : " + lhoLv);
        System.out.println("Defense : " + getLDefense());
    }
}