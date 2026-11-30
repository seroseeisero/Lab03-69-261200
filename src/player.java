public class player {
    private int plv;//// Lc

    private double runBaseSpd;        // r
    private double runSpd;
    private sword sword;              // null = ไม่ใส่ดาบ
    private shield shield;            // null = ไม่ใส่โล่
    private double Mana;
    private double Hp;
    private boolean gotAtk;

    public player(int pLv,int runBaseSpd) {
        this.plv = pLv;
        this.runBaseSpd = runBaseSpd;
        setToMax();
    }

    public double maxSpd() {return runBaseSpd * (0.1 + 0.03 * plv);}
    public double maxHP() {return 100 + 10 * plv;}
    public double maxMana() {return 50 + 2 * plv;}

    public void setToMax() {
        Hp = maxHP();
        Mana = maxMana();
        runSpd = maxSpd();
    }
    public void levelUp() {plv++; setToMax();}

    public double DmgetakenFdab(sword atkerSword){
        if (atkerSword == null) return 0;
        double dmgTake = atkerSword.getSDamage();
        double defense = (shield == null) ? 0 : shield.getLDefense();
        double taken = Math.max(0, dmgTake - defense);
        Hp = Math.max(0, Hp - taken);
        return taken;
    }

    public void equipDab(sword s) {this.sword = s;}
    public void equipLho(shield sh) {this.shield = sh;}
    public void unequipDab() {this.sword = null;}
    public void unequipLho() {this.shield = null;}

    public double getdabDecre() {
        if (sword == null) return 0.0;
        return runBaseSpd * (0.1 + 0.04 * sword.getDabLv());
    }

    public double getlhoDecre() {
        if (shield == null) return 0.0;
        return runBaseSpd * (0.1 + 0.08 * shield.getlhoLv());
    }

    public double getRunSpeed() {
        return Math.max(0, maxSpd() - getdabDecre() - getlhoDecre());
    }

    public void showPstaTus() {
        System.out.println("Player Lv : " + plv);
        System.out.println("Base speed : " + runBaseSpd);
        System.out.println("Run speed : " + getRunSpeed() + "/"+ maxSpd());
        System.out.println("HP : " + Hp + " / " + maxHP());
        System.out.println("Mana : " + Mana + " / " + maxMana());
    }
}