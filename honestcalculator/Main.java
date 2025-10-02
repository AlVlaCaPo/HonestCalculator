package honestcalculator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String msg_0 = "Enter an equation";
        String msg_1 = "Do you even know what numbers are? Stay focused!";
        String msg_2 = "Yes ... an interesting math operation. You've slept through all classes, haven't you?";
        String msg_3 = "Yeah... division by zero. Smart move...";
        String msg_4 = "Do you want to store the result? (y / n):";
        String msg_5 = "Do you want to continue calculations? (y / n):";
        String msg_10 = "Are you sure? It is only one digit! (y / n)";
        String msg_11 = "Don't be silly! It's just one number! Add to the memory? (y / n)";
        String msg_12 = "Last chance! Do you really want to embarrass yourself? (y / n)";

        String pattern = "-?\\d+(.\\d*)?";
        Scanner scanner = new Scanner(System.in);
        double memory = 0;
        double x;
        double y;

        while(true){

            System.out.println(msg_0);
            String equation = scanner.nextLine();
            String[] partsEquation = equation.split(" ");

            if(partsEquation[0].equals("M") || partsEquation[2].equals("M")){

                if(partsEquation[0].equals("M") && partsEquation[2].equals("M")){
                    x = memory;
                    y = memory;
                }else if(partsEquation[0].equals("M")){
                    x  = memory;
                    y = Double.parseDouble(partsEquation[2]);
                }else{
                    x = Double.parseDouble(partsEquation[0]);
                    y = memory;
                }

            }else if(!partsEquation[0].matches(pattern) || !partsEquation[2].matches(pattern)){
                System.out.println(msg_1);
                continue;
            }else{
                x = Double.parseDouble(partsEquation[0]);
                y = Double.parseDouble(partsEquation[2]);
            }


            boolean signValid = switch(partsEquation[1]){
                case "+", "-", "*", "/" -> true;
                default -> false;
            };

            if(!signValid){
                System.out.println(msg_2);
                continue;
            }

            char operator = partsEquation[1].charAt(0);
            check(x, operator, y);

            double result = 0;

            switch(operator){
                case '+' -> result = x + y;
                case '-' -> result = x - y;
                case '*' -> result = x * y;
                case '/' -> {
                    if(y == 0){
                        System.out.println(msg_3);
                        continue;
                    }
                    result = x / y;
                }
            }

            System.out.println(result);

            while(true){

                System.out.println(msg_4);

                char answer = scanner.nextLine().charAt(0);

                if(answer == 'y'){

                    int indexMsg = 10;
                    while(true){
                        if(is_one_digit(result)){
                            String msg = switch (indexMsg){
                                case 10 -> msg_10;
                                case 11 -> msg_11;
                                case 12 -> msg_12;
                                default -> "";
                            };
                            System.out.println(msg);
                            char answer2 = scanner.nextLine().charAt(0);
                            if(answer2 == 'y'){
                                if(indexMsg < 12){
                                    indexMsg++;
                                    continue;
                                }
                                memory = result;
                            }
                        }else{
                            memory = result;
                        }
                        break;
                    }


                }else if(answer != 'n'){
                    continue;
                }

                break;
            }

            boolean isCalculating = false;
            while(true){

                System.out.println(msg_5);

                char answer = scanner.nextLine().charAt(0);

                if(answer == 'y'){
                    isCalculating = true;
                }else if(answer != 'n'){
                    continue;
                }

                break;
            }

            if(isCalculating){
                continue;
            }

            break;

        }


    }

    public static boolean is_one_digit(double number){
        return number > -10 && number < 10 && (Math.floor(number) == number);
    }

    public static void check(double x, char operator, double y){
        //Mensajes
        String msg_6 = " ... lazy";
        String msg_7 = " ... very lazy";
        String msg_8 = " ... very, very lazy";
        String msg_9 = "You are";

        String msg = "";
        if(is_one_digit(x) && is_one_digit(y)){
            msg = msg + msg_6;
        }
        if( (x == 1.0 || y == 1.0) && operator == '*'){
            msg = msg + msg_7;
        }

        if( (x == 0 || y == 0) && (operator == '*' || operator == '+' || operator == '-')){
            msg = msg + msg_8;
        }

        if(!msg.isEmpty()){
            System.out.println(msg_9 + msg);
        }
    }

}
