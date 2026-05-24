import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        ArrayList<String> characters = new ArrayList<>();
        ArrayList<String> actions = new ArrayList<>();
        ArrayList<String> places = new ArrayList<>();
        ArrayList<String> stories = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);


        characters.add("Гном ");
        characters.add("Матильда ");
        characters.add("Кот Борис ");

        actions.add("дерется ");
        actions.add("танцует ");
        actions.add("играет ");

        places.add("в космосе");
        places.add("в клубе");
        places.add("в притоне");

        System.out.println("Добро пожаловать в Генератор случайных историй");
        System.out.println("У нас есть персонажи (" + characters.size() + " шт), " + "действия (" + actions.size()+ " шт), " + "места (" + places.size() + "шт)");
        System.out.println("Выберите пункт: ");
        System.out.println("0 - Меню");
        System.out.println("1 - Добавить персонажа");
        System.out.println("2 - Добавить действие");
        System.out.println("3 - Добавить место");
        System.out.println("4 - Сгенерировать историю");
        System.out.println("5 - Посмотреть все истории");
        System.out.println("6 - Выход");



        while (true) {
            int input = scanner.nextInt();
            scanner.nextLine();
            if(input == 0) {
                System.out.println("У нас есть персонажи (" + characters.size() + " шт), " + "действия (" + actions.size()+ " шт), " + "места (" + places.size() + "шт)");
                System.out.println("Выберите пункт: ");
                System.out.println("0 - Меню");
                System.out.println("1 - Добавить персонажа");
                System.out.println("2 - Добавить действие");
                System.out.println("3 - Добавить место");
                System.out.println("4 - Сгенерировать историю");
                System.out.println("5 - Посмотреть все истории");
                System.out.println("6 - Выход");
            }
            if(input == 1){
                System.out.println("Введите имя персонажа");
                String newCharacter = scanner.nextLine();
                characters.add(newCharacter);
                System.out.println("Добавлен персонаж " + characters.getLast());
            }
            if(input == 2) {
                System.out.println("Введите новое действие");
                String newAction = scanner.nextLine();
                actions.add(newAction);
                System.out.println("Добавлено действие " + actions.getLast());
            }
            if(input == 3) {
                System.out.println("Введите новое место");
                String newPlace = scanner.nextLine();
                places.add(newPlace);
                System.out.println("Добавлено новое место " + places.getLast());
            }
            if(input == 4) {
            Random random = new Random();
            String randomCharacter = null;
            String randomAction = null;
            String randomPlace = null;
            int randomIndexCharacter = random.nextInt(characters.size());
            int randomIndexAction = random.nextInt(actions.size());
            int randomIndexPlace = random.nextInt(places.size());
            for (int i = 0; i <characters.size() ; i++) {
                if(i == randomIndexCharacter) {
                    randomCharacter = characters.get(i);
                    break;
                }
            }
                for (int i = 0; i <actions.size() ; i++) {
                    if(i == randomIndexAction){
                        randomAction = actions.get(i);
                        break;
                    }
                }
                for (int i = 0; i <places.size() ; i++) {
                    if(i == randomIndexPlace) {
                        randomPlace = places.get(i);
                    }
                }
                String fullStory = randomCharacter + " " + randomAction + " " + randomPlace;
                stories.add(fullStory);
                System.out.println(fullStory);

         }
            if(input == 5) {
            for(String story : stories) {
                System.out.println(story);
            }
            }
            if(input == 6) {
                System.out.println("Завершение программы");
                break;
            }
        }



    }
}