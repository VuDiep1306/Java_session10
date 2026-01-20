package exercise03;

import java.util.Scanner;

public class InputData2 {
    public static String getString(Scanner scanner, String suggest) {
        String input = "";
        do {
            System.out.println(suggest);
            input = scanner.nextLine();
            if (input.isEmpty()) {
                System.out.println("Vui long khong de trong");
            }
        } while (input.isEmpty());
        return input;
    }
    public static int getInt(Scanner scanner, String suggest) {
        String rs = "";
        do {
            System.out.println(suggest);
            rs = scanner.nextLine();
            try {
                if (rs.isEmpty()) {
                    System.out.println("Vui long khong bo trong");
                }else if (Integer.parseInt(rs) < 0){
                    System.out.println("Vui long nhap so nguyen lon hon 0");
                }else {
                    break;
                }
            }catch (Exception e) {
                System.out.println("Vui long nhap so nguyen >= 0");
            }
        } while (true);
        return Integer.parseInt(rs);
    }
    public static double getDouble(Scanner scanner , String suggest) {
        String rs = "" ;

        do {
            System.out.println(suggest);
            rs = scanner.nextLine();
            try {
                if (rs.isEmpty()){
                    System.out.println("Vui lòng ko bỏ trống !");
                }else if (Double.parseDouble(rs) < 0){
                    System.out.println(" Vui lòng nhập số thực >= 0 !");
                }else {
                    break;

                }
            }catch (Exception e){
                System.out.println(" Vui lòng nhập số thực >= 0 !");
            }


        }while (true );
        return Double.parseDouble(rs);
    }
}
