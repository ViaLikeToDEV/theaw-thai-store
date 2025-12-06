import java.io.File;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static boolean isFileAvailable(String fileName) {
        File file = new File(fileName);
        return file.exists();
    }

    public static void Exit() {
        System.out.println("===== THEAW THAI STORE =====\nBON VOYAGE!\n=============================");
    }

    public static void MenuInterface() {
        System.out.println("===== THEAW THAI STORE =====");
        System.out.println("1. Show Provinces");
        System.out.println("2. Exit");
        System.out.println("============================");
        System.out.print("Select (1-2) : ");
    }

    public static void ShowProvinceInterface() {
        System.out.println("===== Provinces =====");
        System.out.println("#\tProvinces");
    }

    public static void AfterShowingProvince() {
        System.out.println("==================");
        System.out.print("Select (1-10) or Q to Exit : ");
    }

    public static void ShowHotelInProvinceColumn(String provinceName) {
        System.out.printf("========  %s Hotels =========\n", provinceName);
        System.out.printf("%-3s %-20s %-12s %-30s %-6s\n", "#", "Name", "Price/Day", "Facilities", "Rating");
    }

    public static void AfterShowHotelinProvinceColumn() {
        System.out.println("====================================");
        System.out.print("Enter Q to Return : ");
    }

    public static void main(String[] args) throws FileNotFoundException {
        String provinceFile = "PROVINCE.txt";
        String hotelFile = "HOTEL.txt";

        Scanner kb = new Scanner(System.in);

        while (true) {
            MenuInterface();
            String selector = kb.nextLine();

            if (selector.equals("1")) {
                if (isFileAvailable(provinceFile)) {

                    String[] provinces = new String[10];

                    // วน loop Province menu
                    while (true) {
                        ShowProvinceInterface();
                        int index = 1;
                        Scanner scanner = new Scanner(new File(provinceFile));
                        while (scanner.hasNextLine()) {
                            String line = scanner.nextLine();
                            String[] split = line.split("\t");
                            provinces[index - 1] = split[1];
                            System.out.println(index + "\t" + split[1]);
                            index++;
                        }
                        scanner.close();

                        AfterShowingProvince();
                        String selector2 = kb.nextLine();
                        if (selector2.equalsIgnoreCase("q")) {
                            break;
                        } else {
                            try {
                                int provinceChoice = Integer.parseInt(selector2);
                                if (provinceChoice >= 1 && provinceChoice <= 10 && isFileAvailable(hotelFile)) {
                                    String provinceName = provinces[provinceChoice - 1];
                                    ShowHotelInProvinceColumn(provinceName);

                                    Scanner scanner2 = new Scanner(new File(hotelFile));
                                    int hotelIndex = 1;
                                    while (scanner2.hasNextLine()) {
                                        String line2 = scanner2.nextLine();
                                        line2 = line2.replace("฿", "");
                                        String[] split2 = line2.split("\t");
                                        String name = split2[1];
                                        int provinceId = Integer.parseInt(split2[2]);
                                        double priceDouble = Double.parseDouble(split2[3]);
                                        String price = new DecimalFormat("0.00").format(priceDouble);
                                        String facility = split2[4].replace(",", ", ");
                                        String rating = split2[5];

                                        if (provinceId == (provinceChoice - 1)) {
                                            System.out.printf("%-3d %-20s %-12s %-30s %-6s\n",
                                                    hotelIndex, name, price, facility, rating);
                                            hotelIndex++;
                                        }
                                    }
                                    scanner2.close();

                                    AfterShowHotelinProvinceColumn();
                                    while (true) {
                                        String back = kb.nextLine();
                                        if (back.equalsIgnoreCase("q")) {
                                            break;
                                        }
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input, please try again.");
                            }
                        }
                    }

                } else {
                    System.out.println("File not found");
                }
            } else if (selector.equals("2")) {
                break;
            } else {
                System.out.println("Invalid input, try again.");
            }
        }
        kb.close();
    }
}
