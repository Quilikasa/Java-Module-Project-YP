import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Race {
    private static final int CAR_COUNT = 3;
    private static final int HOURS_COUNT = 24;

    private final List<Car> carList;

    public Race() {
        carList = new ArrayList<>(CAR_COUNT);
    }

    //Сначала нужно задать участников гонки, а потом определять победителя, иначе метод вернет null
    public String calculateWinnerAndGetName() {
        Car leader = null;

        for (int i = 0; i < CAR_COUNT; i++) {
            carList.get(i).calculateAndSaveDistance(HOURS_COUNT);
            if (leader != null) {
                if (leader.getDistance() < carList.get(i).getDistance()) {
                    leader = carList.get(i);
                }
            } else {
                leader = carList.get(i);
            }
        }
        return leader.getName();
    }

    public void setParticipantsFromConsole(Scanner scanner) {
        for (int i = 0; i < CAR_COUNT; i++) {
            Car newParticipant = new Car();

            //Сначала валидация и установка названия
            while (true) {
                System.out.println(String.format("— Введите название машины №%d:", i + 1));

                String name = scanner.nextLine();
                if (!name.isEmpty()) {
                    newParticipant.setName(name);
                    break;
                } else {
                    System.out.println("Вы не ввели название");
                }
            }

            //Затем валидация и установка скорости
            while (true) {
                System.out.println(String.format("— Введите скорость машины №%d:", i + 1));

                String speedStr = scanner.nextLine();
                if(speedStr.isEmpty()) {
                    System.out.println("Вы не ввели скорость");
                    continue;
                }

                int speed;
                try {
                    speed = Integer.parseInt(speedStr);
                } catch (NumberFormatException ex) {
                    speed = 0;
                }

                if(newParticipant.isSpeedValid(speed)) {
                    newParticipant.setSpeed(speed);
                    break;
                } else {
                    System.out.println("Скорость должна быть указана от 0 до 250 км/ч");
                }
            }

            carList.add(newParticipant);
        }
    }
}
