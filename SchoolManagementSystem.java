import java.io.;
import java.util.;

Student Class
class Student {
String id;
String name;
String grade;

Student(String id, String name, String grade) {    
    this.id = id;    
    this.name = name;    
    this.grade = grade;    
}    

public String toString() {    
    return id + "," + name + "," + grade;    
}

}

Teacher Class
class Teacher {
String id;
String name;
String subject;

Teacher(String id, String name, String subject) {    
    this.id = id;    
    this.name = name;    
    this.subject = subject;    
}    

public String toString() {    
    return id + "," + name + "," + subject;    
}

}

Course Class
class Course {
String code;
String name;

Course(String code, String name) {    
    this.code = code;    
    this.name = name;    
}    

public String toString() {    
    return code + "," + name;    
}

}

Fee Class
class Fee {
String studentId;
double amount;

Fee(String studentId, double amount) {    
    this.studentId = studentId;    
    this.amount = amount;    
}    

public String toString() {    
    return studentId + "," + amount;    
}

}

Main Management System
public class SchoolManagementSystem {

static Scanner sc = new Scanner(System.in);    

  
public static void saveToFile(String filename, String data) {    
    try (FileWriter fw = new FileWriter(filename, true)) {    
        fw.write(data + "\n");    
        System.out.println(" Saved successfully!");    
    } catch (IOException e) {    
        System.out.println(" Error while saving: " + e.getMessage());    
    }    
}    

  
public static void readFile(String filename) {    
    try (BufferedReader br = new BufferedReader(new FileReader(filename))) {    
        String line;    
        while ((line = br.readLine()) != null) {    
            System.out.println(line);    
        }    
    } catch (IOException e) {    
        System.out.println(" Error reading file: " + e.getMessage());    
    }    
}    

public static void main(String[] args) {    
    int choice;    
    do {    
        System.out.println("\n School Management System ");    
        System.out.println("1. Add Student");    
        System.out.println("2. View Students");    
        System.out.println("3. Add Teacher");    
        System.out.println("4. View Teachers");    
        System.out.println("5. Add Course");    
        System.out.println("6. View Courses");    
        System.out.println("7. Add Fee");    
        System.out.println("8. View Fees");    
        System.out.println("9. Exit");    
        System.out.print("Enter choice: ");    
        choice = sc.nextInt();    
        sc.nextLine();  

        switch (choice) {    
            case 1:    
                System.out.print("Enter Student ID: ");    
                String sid = sc.nextLine();    
                System.out.print("Enter Student Name: ");    
                String sname = sc.nextLine();    
                System.out.print("Enter Grade: ");    
                String grade = sc.nextLine();    
                Student st = new Student(sid, sname, grade);    
                saveToFile("students.txt", st.toString());    
                break;    

            case 2:    
                System.out.println("--- Student List ---");    
                readFile("students.txt");    
                break;    

            case 3:    
                System.out.print("Enter Teacher ID: ");    
                String tid = sc.nextLine();    
                System.out.print("Enter Teacher Name: ");    
                String tname = sc.nextLine();    
                System.out.print("Enter Subject: ");    
                String subj = sc.nextLine();    
                Teacher t = new Teacher(tid, tname, subj);    
                saveToFile("teachers.txt", t.toString());    
                break;    

            case 4:    
                System.out.println("--- Teacher List ---");    
                readFile("teachers.txt");    
                break;    

            case 5:    
                System.out.print("Enter Course Code: ");    
                String ccode = sc.nextLine();    
                System.out.print("Enter Course Name: ");    
                String cname = sc.nextLine();    
                Course c = new Course(ccode, cname);    
                saveToFile("courses.txt", c.toString());    
                break;    

            case 6:    
                System.out.println("--- Course List ---");    
                readFile("courses.txt");    
                break;    

            case 7:    
                System.out.print("Enter Student ID: ");    
                String fsid = sc.nextLine();    
                System.out.print("Enter Fee Amount: ");    
                double amt = sc.nextDouble();    
                Fee f = new Fee(fsid, amt);    
                saveToFile("fees.txt", f.toString());    
                break;    

            case 8:    
                System.out.println("--- Fees List ---");    
                readFile("fees.txt");    
                break;    

            case 9:    
                System.out.println(" Exiting... Goodbye!");    
                break;    

            default:    
                System.out.println(" Invalid Choice!");    
        }    
    } while (choice != 9);    
}

}
