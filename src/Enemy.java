public class Enemy implements MovePack {

    public String type;

    public Enemy(String type) {
        this.type = type;
    }

    @Override
    public void up() {
        System.out.println(this.type + " si muove in avanti");
    }

    @Override
    public void down() {
        System.out.println(this.type + " si muove indietro");
    }

    @Override
    public void left() {
        System.out.println(this.type + " si muove a sinistra");
    }

    @Override
    public void right() {
        System.out.println(this.type + " si muove a destra");
    }
}
