public class Main {
    public static void main(String[] args) {
        player p = new player(1, 20);
        sword dab = new sword(20, 1);
        shield lho = new shield(5, 2);

        p.showPstaTus();

        dab.slvUp();
        lho.lholvUp();
        dab.showDabstatus();
        lho.showLhostatus();

        p.equipDab(dab);
        p.equipLho(lho);
        p.showPstaTus();

        p.DmgetakenFdab(new sword(20, 1));
        p.unequipDab();
        p.unequipLho();
        p.levelUp();
        p.showPstaTus();
    }
}