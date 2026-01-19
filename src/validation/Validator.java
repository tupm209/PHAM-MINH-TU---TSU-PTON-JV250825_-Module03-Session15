package validation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Validator {
    public static String getString(Scanner sc, String s){
        String input = "";
        do {
            System.out.println(s);
            input = sc.nextLine().trim();
            if(input.isEmpty()){
                System.err.println("Không được để trống");
            }else{
                break;
            }
        }while (true);
        return input;
    }

    public static int getInt(Scanner sc, String s){
        String input = "";
        do {
            input = getString(sc, s);
            try{
                return Integer.parseInt(input);

            }catch (NumberFormatException e){
                System.err.println("Không phải định dạng số");
            }
        }while (true);
    }

    public static Float getFloat(Scanner sc, String s){
        String input = "";
        do {
            input = getString(sc, s);
            try{
                return Float.parseFloat(input);

            }catch (NumberFormatException e){
                System.err.println("Không phải định dạng số");
            }
        }while (true);
    }

    public static LocalDate getDate(Scanner sc, String s){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        do {
            String input = getString(sc, s);
            try {
                return LocalDate.parse(input, formatter);
            }catch (Exception e){
                System.err.println("Nhập định dạng ngày dd/MM/yyyy");
            }
        }while (true);
    }

    public static boolean getStatus(Scanner sc, String s){
        String input = "";
        do {
            input = getString(sc, s).toLowerCase();
            switch (input){
                case "true":
                    System.out.println("Đang bán");
                    return true;
                case "false":
                    System.out.println("Chưa bán");
                    return false;
                default:
                    System.err.println("Nhập true(Đang bán) hoặc false(Chưa bán)");
            }
        }while (true);
    }
}
