public class Main {

    public static void main(String[] args) {

        System.out.println("===== GAME CHARACTERS =====");

        GameCharacter character;

        character = new Warrior();
        character.attack();

        character = new Mage();
        character.attack();

        character = new Archer();
        character.attack();
    }
}
