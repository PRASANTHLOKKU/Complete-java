package Problems;

import java.util.List;
import java.util.Scanner;

public class Academic {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Degree

        System.out.print("Enter the degree: ");
        String degree = sc.nextLine();

        switch (degree) {
            case "B.Tech":

                System.out.print("Enter your branch: ");
                String branch = sc.next();

                switch (branch) {
                    case "CSE":

                        System.out.print("Enter the year you are studying: ");
                        int year = sc.nextInt();
                        switch (year) {
                            case 1:
                                System.out.println("List of subjects:");
                                List<String> sub = List.of("Maths 1", "Engineering Physics",
                                        "Basic Electrical Engineering", "Programming in C");

                                for (int i = 1; i <= sub.size(); i++) {
                                    System.out.println(" " + i + "." + sub.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab = List.of("Physics lab", "Electrical lab", "C programming lab");

                                for (int i = 1; i <= lab.size(); i++) {
                                    System.out.println(" " + i + "." + lab.get(i - 1));
                                }
                                break;
                            case 2:
                                System.out.println("List of subjects:");
                                List<String> sub_2 = List.of("Data Structures", "Digital Logic Design",
                                        "Operating Systems", "Database Management Systems");

                                for (int i = 1; i <= sub_2.size(); i++) {
                                    System.out.println(" " + i + "." + sub_2.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_2 = List.of("Data Structures Lab", "OS Lab", "DBMS Lab");

                                for (int i = 1; i <= lab_2.size(); i++) {
                                    System.out.println(" " + i + "." + lab_2.get(i - 1));
                                }
                                break;
                            case 3:
                                System.out.println("List of subjects:");
                                List<String> sub_3 = List.of("Computer Networks", "Software Engineering",
                                        "Compiler Design", "Artificial Intelligence");

                                for (int i = 1; i <= sub_3.size(); i++) {
                                    System.out.println(" " + i + "." + sub_3.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_3 = List.of("Networks Lab", "Software Engineering Lab", "AI Lab");

                                for (int i = 1; i <= lab_3.size(); i++) {
                                    System.out.println(" " + i + "." + lab_3.get(i - 1));
                                }
                                break;
                            default:
                                System.out.println("ENTERED THE WRONG YEAR!!!!....");
                        }
                        break;
                    case "ECE":
                        System.out.print("Enter the year you are studying: ");
                        year = sc.nextInt();

                        switch (year) {
                            case 1:
                                System.out.println("List of subjects:");
                                List<String> sub = List.of("Mathematics 1", "Engineering Chemistry",
                                        "Basic Electronics", "Engineering Mechanics");

                                for (int i = 1; i <= sub.size(); i++) {
                                    System.out.println(" " + i + "." + sub.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab = List.of("Chemistry lab", "Electronic lab", "Mechanics lab");

                                for (int i = 1; i <= lab.size(); i++) {
                                    System.out.println(" " + i + "." + lab.get(i - 1));
                                }

                                break;
                            case 2:
                                System.out.println("List of subjects:");
                                List<String> sub_2 = List.of("Signals and Systems", "Analog Electronics",
                                        "Microprocessors", "Communication Systems");

                                for (int i = 1; i <= sub_2.size(); i++) {
                                    System.out.println(" " + i + "." + sub_2.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_2 = List.of("Analog Lab", "Microprocessors Lab", "Signals Lab");

                                for (int i = 1; i <= lab_2.size(); i++) {
                                    System.out.println(" " + i + "." + lab_2.get(i - 1));
                                }
                                break;
                            case 3:
                                System.out.println("List of subjects:");
                                List<String> sub_3 = List.of("Digital Communication", "VLSI Design", "Embedded Systems",
                                        "Antennas and Wave Propagation");

                                for (int i = 1; i <= sub_3.size(); i++) {
                                    System.out.println(" " + i + "." + sub_3.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_3 = List.of("Digital Communication Lab", "VLSI Lab",
                                        "Embedded Systems Lab");

                                for (int i = 1; i <= lab_3.size(); i++) {
                                    System.out.println(" " + i + "." + lab_3.get(i - 1));
                                }
                                break;
                                default:
                                    System.out.println("ENTERED THE WRONG YEAR!!!!....");
                        }
                        break;
                    case "MEC":
                        System.out.print("Enter the year you are studying: ");
                        year = sc.nextInt();

                        switch (year) {
                            case 1:
                                System.out.println("List of subjects:");
                                List<String> sub = List.of("Engineering Mathematics", "Engineering Graphics", "Thermodynamics", "Material Science");

                                for (int i = 1; i <= sub.size(); i++) {
                                    System.out.println(" " + i + "." + sub.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab = List.of("Graphics Lab", "Workshop Lab", "Material Testing Lab ");

                                for (int i = 1; i <= lab.size(); i++) {
                                    System.out.println(" " + i + "." + lab.get(i - 1));
                                }

                                break;
                            case 2:
                                System.out.println("List of subjects:");
                                List<String> sub_2 = List.of("Fluid Mechanics", "Manufacturing Technology", "Machine Design", "Heat Transfer");

                                for (int i = 1; i <= sub_2.size(); i++) {
                                    System.out.println(" " + i + "." + sub_2.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_2 = List.of("Fluid Mechanics Lab", "Manufacturing Lab", "Heat Transfer Lab");

                                for (int i = 1; i <= lab_2.size(); i++) {
                                    System.out.println(" " + i + "." + lab_2.get(i - 1));
                                }
                                break;
                            case 3:
                                System.out.println("List of subjects:");
                                List<String> sub_3 = List.of("Automobile Engineering", "Industrial Engineering", "Robotics", "Power Plant Engineering");

                                for (int i = 1; i <= sub_3.size(); i++) {
                                    System.out.println(" " + i + "." + sub_3.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_3 = List.of("Automobile Lab", "Robotics Lab", "CAD/CAM Lab");

                                for (int i = 1; i <= lab_3.size(); i++) {
                                    System.out.println(" " + i + "." + lab_3.get(i - 1));
                                }
                                break;
                                default:
                                    System.out.println("ENTERED THE WRONG YEAR!!!!....");
                        }
                        break;
                    case "CIVIL":
                        System.out.print("Enter the year you are studying: ");
                        year = sc.nextInt();

                        switch (year) {
                            case 1:
                                System.out.println("List of subjects:");
                                List<String> sub = List.of("Engineering Mathematics", "Engineering Mechanics", "Building Materials", "Environmental Studies");

                                for (int i = 1; i <= sub.size(); i++) {
                                    System.out.println(" " + i + "." + sub.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab = List.of("Materials Lab", "Surveying Lab", "Environmental Lab");

                                for (int i = 1; i <= lab.size(); i++) {
                                    System.out.println(" " + i + "." + lab.get(i - 1));
                                }

                                break;
                            case 2:
                                System.out.println("List of subjects:");
                                List<String> sub_2 = List.of("Structural Analysis", "Geotechnical Engineering", "Hydrology", "Transportation Engineering");

                                for (int i = 1; i <= sub_2.size(); i++) {
                                    System.out.println(" " + i + "." + sub_2.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_2 = List.of("Geotechnical Lab", "Hydrology Lab", "Structural Lab");

                                for (int i = 1; i <= lab_2.size(); i++) {
                                    System.out.println(" " + i + "." + lab_2.get(i - 1));
                                }
                                break;
                            case 3:
                                System.out.println("List of subjects:");
                                List<String> sub_3 = List.of("Concrete Technology", "Irrigation Engineering", "Environmental Engineering", "Construction Planning");

                                for (int i = 1; i <= sub_3.size(); i++) {
                                    System.out.println(" " + i + "." + sub_3.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_3 = List.of("Concrete Lab", "Environmental Engineering Lab", "Survey Advanced Lab");

                                for (int i = 1; i <= lab_3.size(); i++) {
                                    System.out.println(" " + i + "." + lab_3.get(i - 1));
                                }
                                break;
                                default:
                                    System.out.println("ENTERED THE WRONG YEAR!!!!....");
                        }
                        break;
                    case "EEE":
                        System.out.print("Enter the year you are studying: ");
                        year = sc.nextInt();

                        switch (year) {
                            case 1:
                                System.out.println("List of subjects:");
                                List<String> sub = List.of("Mathematics I", "Basic Electrical Circuits", "Engineering Physics", "Electronic Devices");

                                for (int i = 1; i <= sub.size(); i++) {
                                    System.out.println(" " + i + "." + sub.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab = List.of("Electrical Circuits Lab", "Physics Lab", "Devices Lab");

                                for (int i = 1; i <= lab.size(); i++) {
                                    System.out.println(" " + i + "." + lab.get(i - 1));
                                }

                                break;
                            case 2:
                                System.out.println("List of subjects:");
                                List<String> sub_2 = List.of("Power Systems", "Control Systems", "Electrical Machines", "Signals and Systems");

                                for (int i = 1; i <= sub_2.size(); i++) {
                                    System.out.println(" " + i + "." + sub_2.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_2 = List.of("Machines Lab", "Control Systems Lab", "Power Systems Lab");

                                for (int i = 1; i <= lab_2.size(); i++) {
                                    System.out.println(" " + i + "." + lab_2.get(i - 1));
                                }
                                break;
                            case 3:
                                System.out.println("List of subjects:");
                                List<String> sub_3 = List.of("Renewable Energy Systems", "High Voltage Engineering", "Power Electronics", "Smart Grid Technology");

                                for (int i = 1; i <= sub_3.size(); i++) {
                                    System.out.println(" " + i + "." + sub_3.get(i - 1));
                                }
                                System.out.println("List of labs:");
                                List<String> lab_3 = List.of("Power Electronics Lab", "High Voltage Lab", "Renewable Energy Lab");

                                for (int i = 1; i <= lab_3.size(); i++) {
                                    System.out.println(" " + i + "." + lab_3.get(i - 1));
                                }
                                break;
                                default:
                                    System.out.println("ENTERED THE WRONG YEAR!!!!....");
                        }
                        break;
                    default:
                        System.out.println("ENTERED THE WRONG BRANCH");
                }
                break;
            default:
                System.out.println("YOU ENTERED THE WRONG DEGREE!!!!....");
        }
        sc.close();

    }
}
