public class sword {
    private int dabLv;          // level ของดาบ
    private double swordBaseDmg;    // d

    public sword(double baseDamage,int dabLv) {
        this.swordBaseDmg = baseDamage;
        this.dabLv = dabLv;
    }

    public int getDabLv() {
        return dabLv;
    }

    public void slvUp() {
        System.out.println("slvUp!! ");
        dabLv++;
    }

    // sword damage = d*(1+0.1*Ls)
    public double getSDamage() {
        return swordBaseDmg * (1 + 0.1 * dabLv);
    }

    public void showDabstatus(){
        System.out.println("Dab Lv : " + dabLv);
        System.out.println("Dab dmg: " + getSDamage());
    }
}