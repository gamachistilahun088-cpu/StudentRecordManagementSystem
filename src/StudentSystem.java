import java.io.*;
import java.util.*;

class Student implements Serializable {
    String id, name, dept;
    double gpa;

    Student(String id, String name, String dept, double gpa) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.gpa = gpa;
    }

    public String toString() {
        return id + "," + name + "," + dept + "," + gpa;
    }
}

public class StudentSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> list = new ArrayList<>();

    static File folder = new File("StudentFiles");
    static File textFile = new File(folder, "students.txt");
    static File binFile = new File(folder, "students.dat");
    static File objFile = new File(folder, "students.ser");
    static File backupFile = new File(folder, "backup.txt");

    public static void main(String[] args) {
        createFiles();
        readText();

        int ch;
        do {
            System.out.println("\n1.Add  2.Search  3.Update  4.Delete  5.Display");
            System.out.println("6.Report  7.File Info  8.Backup  9.Binary  10.Object  0.Exit");
            System.out.print("Choose: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> add();
                case 2 -> search();
                case 3 -> update();
                case 4 -> delete();
                case 5 -> display();
                case 6 -> report();
                case 7 -> fileInfo();
                case 8 -> backup();
                case 9 -> saveBinary();
                case 10 -> saveObject();
                case 0 -> System.out.println("Finished.");
                default -> System.out.println("Invalid choice.");
            }
        } while (ch != 0);
    }

    static void createFiles() {
        try {
            folder.mkdir();
            textFile.createNewFile();
            binFile.createNewFile();
            objFile.createNewFile();
            backupFile.createNewFile();
        } catch (Exception e) {
            System.out.println("File error.");
        }
    }

    static void add() {
        try {
            System.out.print("ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String dept = sc.nextLine();

            System.out.print("GPA: ");
            double gpa = sc.nextDouble();
            sc.nextLine();

            list.add(new Student(id, name, dept, gpa));
            saveText();
            System.out.println("Student added.");
        } catch (Exception e) {
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    static void search() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Student s : list) {
            if (s.id.equals(id)) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void update() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Student s : list) {
            if (s.id.equals(id)) {
                System.out.print("New name: ");
                s.name = sc.nextLine();

                System.out.print("New department: ");
                s.dept = sc.nextLine();

                System.out.print("New GPA: ");
                s.gpa = sc.nextDouble();
                sc.nextLine();

                saveText();
                System.out.println("Updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void delete() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        list.removeIf(s -> s.id.equals(id));
        saveText();
        System.out.println("Deleted if ID existed.");
    }

    static void display() {
        for (Student s : list) {
            System.out.println(s);
        }
    }

    static void report() {
        if (list.isEmpty()) {
            System.out.println("No students.");
            return;
        }

        double sum = 0, max = list.get(0).gpa, min = list.get(0).gpa;

        for (Student s : list) {
            sum += s.gpa;
            if (s.gpa > max) max = s.gpa;
            if (s.gpa < min) min = s.gpa;
        }

        System.out.println("Total Students: " + list.size());
        System.out.println("Highest GPA: " + max);
        System.out.println("Lowest GPA: " + min);
        System.out.println("Average GPA: " + (sum / list.size()));
    }

    static void saveText() {
        try (PrintWriter pw = new PrintWriter(textFile)) {
            for (Student s : list) {
                pw.println(s);
            }
        } catch (Exception e) {
            System.out.println("Save error.");
        }
    }

    static void readText() {
        try (Scanner fr = new Scanner(textFile)) {
            while (fr.hasNextLine()) {
                String[] d = fr.nextLine().split(",");
                list.add(new Student(d[0], d[1], d[2], Double.parseDouble(d[3])));
            }
        } catch (Exception e) {
            System.out.println("Read error.");
        }
    }

    static void saveBinary() {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(binFile))) {
            dos.writeInt(list.size());
            for (Student s : list) {
                dos.writeUTF(s.id);
                dos.writeUTF(s.name);
                dos.writeUTF(s.dept);
                dos.writeDouble(s.gpa);
            }
            System.out.println("Saved binary file.");
        } catch (Exception e) {
            System.out.println("Binary error.");
        }
    }

    static void saveObject() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(objFile))) {
            oos.writeObject(list);
            System.out.println("Saved object file.");
        } catch (Exception e) {
            System.out.println("Object error.");
        }
    }

    static void fileInfo() {
        System.out.println("Name: " + textFile.getName());
        System.out.println("Path: " + textFile.getAbsolutePath());
        System.out.println("Size: " + textFile.length() + " bytes");
        System.out.println("Last Modified: " + new Date(textFile.lastModified()));
    }

    static void backup() {
        try (
                BufferedInputStream in = new BufferedInputStream(new FileInputStream(textFile));
                BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(backupFile))
        ) {
            int data;
            while ((data = in.read()) != -1) {
                out.write(data);
            }
            System.out.println("Backup created.");
        } catch (Exception e) {
            System.out.println("Backup error.");
        }
    }
}