public abstract class Player implements MovePack {
    
    public String name;
    private int id_player;
    public String character;


    public Player(String name, int id_player, String character) {
        this.name = name;
        this.id_player = id_player;
        this.character = character;
    }

    public int getIdPlayer(){
        return id_player;
    }

    public String getName() {
        return name;
    }

    public String getCharacter() {
        return character;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId_player(int id_player) {
        this.id_player = id_player;
    }

    public void setCharacter(String character) {
        this.character = character;
    }
    
    @Override
    public void up(){
        System.out.println(this.name + " si muove in avanti");
    }

    @Override
    public void down(){
        System.out.println(this.name + " si muove indietro");
    }

    @Override
    public void left(){
        System.out.println(this.name + " si muove a sinistra");
    }

        @Override
    public void right(){
        System.out.println(this.name + " si muove a destra");
    }
  
}