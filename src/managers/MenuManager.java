package managers;

import dao.MemberDAO;
import models.*;
import java.util.Scanner;
import java.util.List;

public class MenuManager {
    private MemberDAO dao = new MemberDAO();
    private Scanner sc = new Scanner(System.in);

    public void run() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- STAFF MANAGEMENT ---"); //
            System.out.println("1. Add Regular Member");
            System.out.println("2. Add Premium Member");
            System.out.println("3. View All Members");
            System.out.println("4. View Regular Only");
            System.out.println("5. View Premium Only");
            System.out.println("6. Update Member (Week 8)");
            System.out.println("7. Delete Member (Week 8)");
            System.out.println("--- SEARCH & FILTER ---");
            System.out.println("8. Search by Name");
            System.out.println("9. Search by Trainer");
            System.out.println("10. Search by Fee (Salary >= X)");
            System.out.println("11. Search by Age Range");
            System.out.println("--- DEMO ---");
            System.out.println("12. Polymorphism Demo");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            if (!sc.hasNextInt()) {
                sc.next();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        addMember(false);
                        break;
                    case 2:
                        addMember(true);
                        break;
                    case 3:
                        showList(dao.getAll());
                        break;
                    case 4:
                        showList(dao.getRegularOnly());
                        break;
                    case 5:
                        showList(dao.getPremiumOnly());
                        break;
                    case 6:
                        updateMember();
                        break;
                    case 7:
                        deleteMember();
                        break;
                    case 8:
                        searchByName();
                        break;
                    case 9:
                        searchByTrainer();
                        break;
                    case 10:
                        searchByFee();
                        break;
                    case 11:
                        searchByAge();
                        break;
                    case 12:
                        polyDemo();
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addMember(boolean isPremium) throws Exception {
        System.out.print("Name: ");
        String n = sc.nextLine();
        System.out.print("Age: ");
        int a = sc.nextInt();
        System.out.print("Fee: ");
        double f = sc.nextDouble();
        sc.nextLine();
        String t = "None";
        if (isPremium) {
            System.out.print("Trainer Name: ");
            t = sc.nextLine();
        }
        dao.add(n, a, f, t);
    }

    private void showList(List<Member> list) {
        if (list.isEmpty()) System.out.println("Not found.");
        for (Member m : list) System.out.println(m);
    }

    private void updateMember() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("New Name: ");
        String n = sc.nextLine();
        System.out.print("New Age: ");
        int a = sc.nextInt();
        System.out.print("New Fee: ");
        double f = sc.nextDouble();
        sc.nextLine();
        System.out.print("New Trainer: ");
        String t = sc.nextLine();
        dao.update(id, n, a, f, t);
    }

    private void deleteMember() {
        System.out.print("ID to delete: ");
        dao.delete(sc.nextInt());
    }

    private void searchByName() {
        System.out.print("Enter Name: ");
        showList(dao.search(sc.nextLine()));
    }

    private void searchByTrainer() {
        System.out.print("Enter Trainer: ");
        showList(dao.searchByTrainer(sc.nextLine()));
    }

    private void searchByFee() {
        System.out.print("Enter Min Fee: ");
        double fee = sc.nextDouble();
        sc.nextLine();
        showList(dao.searchByFee(fee));
    }

    private void searchByAge() {
        System.out.print("Enter Min Age: ");
        int min = sc.nextInt();
        System.out.print("Enter Max Age: ");
        int max = sc.nextInt();
        sc.nextLine();
        showList(dao.searchByAgeRange(min, max));
    }

    private void polyDemo() {
        System.out.println("--- Polymorphism Demo ---");
        for (Member m : dao.getAll()) m.checkIn();
    }
}