import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        Malysh malysh = new Malysh();
        Karlson karlson = new Karlson();

        Character[] characters = {malysh, karlson};

        System.out.println("Начало истории");

        malysh.think();
        malysh.disagree();
        malysh.insist();

        karlson.getAngry();
        karlson.flyToHouse();

        System.out.println("Пора садиться за стол.");

        try {
            malysh.sendSignal(karlson);

            int minutes = random.nextInt(5) + 1;

            System.out.println("Прошло минут: " + minutes);

            if (minutes > 3) {
                malysh.speak("Почему он так долго не возвращается?");
            }

            malysh.sendSignal(karlson);

        } catch (SignalException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Конец истории");

        for (Character character : characters) {
            System.out.println(character);
        }

        try {
            karlson.receiveSignal(new Signal(null));
        } catch (SignalException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(characters[2]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Персонаж не найден");
        }
    }
}