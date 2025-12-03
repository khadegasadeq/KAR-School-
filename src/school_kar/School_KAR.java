package school_kar;

import java.io.File;

import java.util.ArrayList;
import java.util.Scanner;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class School_KAR {

    static Scanner scanner = new Scanner(System.in);

    static {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║            🎓 WELCOME TO KAR SCHOOL 🎓            ║");
        System.out.println("║                 -- SYSTEM --                    ║");
        System.out.println("╚════════════════════════════╝");

        System.out.println("\nThis system is exclusively for the");
        System.out.println("OWNER of this school.");
        System.out.println("It is used for adding and saving data.");
        System.out.println("==========================================================");
        System.out.println("\n🔧 Coded by Software Engineers:");
        System.out.println("• Khadega Sadeq Ahmed Mohammed Aldhabi");
        System.out.println("• Ansam Abdulrahman Ismail Al-Omari");
        System.out.println("• Rafa Marwan Ahmed Saif");
        System.out.println("• Rawan Sameer Abdullah Hassan");

        System.out.println("\n📚 Department: Software Engineering");
        System.out.println("🎓 Level: 2 | Batch Number: 20");
        System.out.println("👩‍🏫 Supervised by Engineer: Rania Fuad");
        System.out.println("📅 Creation Date: 8 May 2025");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\nChoose a section to access:");
            System.out.println("1. Student");
            System.out.println("2. Teacher");
            System.out.println("3. Supervisor");
            System.out.println("4. Manager");
            System.out.println("5. Schedule");
            System.out.println("6. Subject");
            System.out.println("7. ClassRoom");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.println("You are now in the Enrollment section ✍️");
                    handleStudentSection();
                    break;

                case 2:
                    System.out.println("You are now in the Teacher section 👩‍🏫");
                    teacherSection();
                    break;

                case 3:
                    System.out.println("You are now in the Supervisor section 🕵️‍♂️");
                    supervisorSection();
                    break;

                case 4:
                    System.out.println("You are now in the Manager section 👨‍💼");
                    managerSection();
                    break;

                case 5:
                    System.out.println("You are now in the Schedule section 📅");
                    scheduleSection();
                    break;

                case 6:
                    System.out.println("You are now in the Subject section 📚");
                    subjectSection();
                    break;

                case 7:
                    System.out.println("You are now in the ClassRoom section 🏫");
                    classRoomSection();
                    break;

                case 0:
                    System.out.println("Exiting program... 👋");
                    break;

                default:
                    System.out.println("Invalid choice, please try again ❌");
            }

        } while (choice != 0);

        scanner.close();
    }

    public static void handleStudentSection() {
        ArrayList<Enrollment> enrollments = new ArrayList<>();
        ArrayList<Subject> subjects = new ArrayList<>();
        File file = new File("enrollments.ser");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                enrollments = (ArrayList<Enrollment>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Warning: Couldn't load enrollments. Starting new list.");
            }
        }

        int choice;

        do {
            System.out.println("\n📚 Student Section - Choose an option:");
            System.out.println("1. Register New Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Add Grade to Student");
            System.out.println("4. Show Student Grades");
            System.out.println("0. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Date of Birth (year): ");
                    int dob = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Sex (M/F): ");
                    char sex = scanner.nextLine().toUpperCase().charAt(0);

                    System.out.print("Enter Academic Year: ");
                    String year = scanner.nextLine();

                    Student student = new Student(id, name, dob);
                    Enrollment enrollment = new Enrollment(student, sex, year);
                    enrollments.add(enrollment);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("enrollments.ser"))) {
                        oos.writeObject(enrollments);
                        System.out.println("✅ Student registered and saved.");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;

                case 2:
                    if (enrollments.isEmpty()) {
                        System.out.println("⚠️ No students registered.");
                    } else {
                        for (int i = 0; i < enrollments.size(); i++) {
                            System.out.println((i + 1) + ". " + enrollments.get(i));
                        }
                    }
                    break;

                case 3:
                    if (enrollments.isEmpty()) {
                        System.out.println("⚠️ No students available.");
                        break;
                    }

                    System.out.println("Select a student by number:");
                    for (int i = 0; i < enrollments.size(); i++) {
                        System.out.println((i + 1) + ". " + enrollments.get(i).getStudent().getName());
                    }

                    int studentIndex = scanner.nextInt() - 1;
                    scanner.nextLine();
                    if (studentIndex < 0 || studentIndex >= enrollments.size()) {
                        System.out.println("Invalid selection.");
                        break;
                    }

                    Student selectedStudent = enrollments.get(studentIndex).getStudent();

                    System.out.print("Enter Subject Name: ");
                    String subjectName = scanner.nextLine();

                    System.out.print("Enter Subject Code: ");
                    String subjectCode = scanner.nextLine();

                    System.out.print("Enter Credit Hours: ");
                    int creditHours = scanner.nextInt();
                    scanner.nextLine();

                    Subject subject = new Subject(subjectName, subjectCode, creditHours); // No teacher for now
                    subjects.add(subject);

                    System.out.print("Enter Grade: ");
                    double score = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter Term (e.g. Fall 2024): ");
                    String term = scanner.nextLine();

                    subject.addGrade(selectedStudent, score, term);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("enrollments.ser"))) {
                        oos.writeObject(enrollments);
                        System.out.println("✅ Grade added and saved.");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    break;

                case 4:
                    if (enrollments.isEmpty()) {
                        System.out.println("⚠️ No students available.");
                        break;
                    }

                    System.out.println("Select a student to view grades:");
                    for (int i = 0; i < enrollments.size(); i++) {
                        System.out.println((i + 1) + ". " + enrollments.get(i).getStudent().getName());
                    }

                    int index = scanner.nextInt() - 1;
                    scanner.nextLine();
                    if (index < 0 || index >= enrollments.size()) {
                        System.out.println("Invalid selection.");
                        break;
                    }

                    Student s = enrollments.get(index).getStudent();
                    ArrayList<Grade> grades = s.getGrades();
                    if (grades.isEmpty()) {
                        System.out.println("No grades found for this student.");
                    } else {
                        for (Grade g : grades) {
                            System.out.println(g);
                        }
                    }
                    break;

                case 0:
                    System.out.println("📤 Exiting Student Section...");
                    break;

                default:
                    System.out.println("❌ Invalid option.");
            }

        } while (choice != 0);
    }

    public static void teacherSection() {
        ArrayList<Teacher> teachers = new ArrayList<>();
        File file = new File("teachers.ser");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                teachers = (ArrayList<Teacher>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Couldn't load teachers. Starting new list.");
            }
        }

        int choice;
        do {
            System.out.println("\n📚 Teacher Section:");
            System.out.println("1 - Add Teacher");
            System.out.println("2 - List Teachers");
            System.out.println("0 - Back");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter birth year: ");
                    int dob = scanner.nextInt();
                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    System.out.print("Enter appointment year: ");
                    int doa = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter phone number: ");
                    String phone = scanner.nextLine();

                    Teacher teacher = new Teacher(id, name, dob, salary, doa, phone);
                    teachers.add(teacher);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                        oos.writeObject(teachers);
                        System.out.println("✅ Teacher saved.");
                    } catch (IOException e) {
                        System.out.println("❌ Error saving teacher.");
                    }
                    break;

                case 2:
                    if (teachers.isEmpty()) {
                        System.out.println("No teachers found.");
                    } else {
                        for (Teacher t : teachers) {
                            System.out.println(t);
                        }
                    }
                    break;

                case 0:
                    System.out.println("⬅️ Returning...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void supervisorSection() {
        ArrayList<Supervisor> supervisors = new ArrayList<>();
        File file = new File("supervisors.ser");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                supervisors = (ArrayList<Supervisor>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Couldn't load supervisors.");
            }
        }

        int choice;
        do {
            System.out.println("\n👨‍🏫 Supervisor Section:");
            System.out.println("1 - Add Supervisor");
            System.out.println("2 - List Supervisors");
            System.out.println("0 - Back");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter birth year: ");
                    int dob = scanner.nextInt();
                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter area of supervision: ");
                    String area = scanner.nextLine();

                    Supervisor supervisor = new Supervisor(id, name, dob, salary, area);
                    supervisors.add(supervisor);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                        oos.writeObject(supervisors);
                        System.out.println("✅ Supervisor saved.");
                    } catch (IOException e) {
                        System.out.println("❌ Error saving supervisor.");
                    }
                    break;

                case 2:
                    if (supervisors.isEmpty()) {
                        System.out.println("No supervisors found.");
                    } else {
                        for (Supervisor s : supervisors) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 0:
                    System.out.println("⬅️ Returning...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void managerSection() {
        ArrayList<Manager> managers = new ArrayList<>();
        File file = new File("managers.ser");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                managers = (ArrayList<Manager>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Couldn't load managers.");
            }
        }

        int choice;
        do {
            System.out.println("\n🧑‍💼 Manager Section:");
            System.out.println("1 - Add Manager");
            System.out.println("2 - List Managers");
            System.out.println("0 - Back");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter birth year: ");
                    int dob = scanner.nextInt();
                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();

                    Manager manager = new Manager(id, name, dob, salary);
                    managers.add(manager);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                        oos.writeObject(managers);
                        System.out.println("✅ Manager saved.");
                    } catch (IOException e) {
                        System.out.println("❌ Error saving manager.");
                    }
                    break;

                case 2:
                    if (managers.isEmpty()) {
                        System.out.println("No managers found.");
                    } else {
                        for (Manager m : managers) {
                            System.out.println(m);
                        }
                    }
                    break;

                case 0:
                    System.out.println("⬅️ Returning...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void subjectSection() {
        ArrayList<Subject> subjects = new ArrayList<>();
        File file = new File("subjects.ser");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                subjects = (ArrayList<Subject>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Couldn't load subjects.");
            }
        }

        int choice;
        do {
            System.out.println("\n📚 Subject Section:");
            System.out.println("1 - Add Subject");
            System.out.println("2 - List Subjects");
            System.out.println("0 - Back");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter subject name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter subject code: ");
                    String code = scanner.nextLine();
                    System.out.print("Enter credit hours: ");
                    int credits = scanner.nextInt();
                    scanner.nextLine();
                    Subject subject = new Subject(name, code, credits);
                    subjects.add(subject);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                        oos.writeObject(subjects);
                        System.out.println("✅ Subject saved.");
                    } catch (IOException e) {
                        System.out.println("❌ Error saving subject.");
                    }
                    break;

                case 2:
                    if (subjects.isEmpty()) {
                        System.out.println("No subjects found.");
                    } else {
                        for (Subject s : subjects) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void classRoomSection() {
        ArrayList<ClassRoom> classRooms = new ArrayList<>();
        File file = new File("classrooms.ser");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                classRooms = (ArrayList<ClassRoom>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Couldn't load classrooms.");
            }
        }

        int choice;
        do {
            System.out.println("\n🏫 ClassRoom Section:");
            System.out.println("1 - Add ClassRoom");
            System.out.println("2 - List ClassRooms");
            System.out.println("0 - Back");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter room number: ");
                    String room = scanner.nextLine();
                    System.out.print("Enter capacity: ");
                    int capacity = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter grade level: ");
                    String grade = scanner.nextLine();

                    ClassRoom classRoom = new ClassRoom(room, capacity, grade);
                    classRooms.add(classRoom);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                        oos.writeObject(classRooms);
                        System.out.println("✅ ClassRoom saved.");
                    } catch (IOException e) {
                        System.out.println("❌ Error saving classroom.");
                    }
                    break;

                case 2:
                    if (classRooms.isEmpty()) {
                        System.out.println("No classrooms found.");
                    } else {
                        for (ClassRoom cr : classRooms) {
                            System.out.println(cr);
                        }
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void scheduleSection() {
        ArrayList<Schedule> schedules = new ArrayList<>();
        File file = new File("schedules.ser");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                schedules = (ArrayList<Schedule>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Couldn't load schedules.");
            }
        }

        int choice;
        do {
            System.out.println("\n📅 Schedule Section:");
            System.out.println("1 - Add Schedule");
            System.out.println("2 - List Schedules");
            System.out.println("0 - Back");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter subject name: ");
                    String subName = scanner.nextLine();
                    System.out.print("Enter subject code: ");
                    String code = scanner.nextLine();
                    Subject subject = new Subject(subName, code, 3);

                    System.out.print("Enter room number: ");
                    String roomNum = scanner.nextLine();
                    System.out.print("Enter capacity: ");
                    int capacity = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter grade level: ");
                    String grade = scanner.nextLine();
                    ClassRoom classRoom = new ClassRoom(roomNum, capacity, grade);

                    System.out.print("Enter start time: ");
                    String start = scanner.nextLine();
                    System.out.print("Enter end time: ");
                    String end = scanner.nextLine();

                    Schedule schedule = new Schedule(subject, classRoom, start, end);
                    schedules.add(schedule);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                        oos.writeObject(schedules);
                        System.out.println("✅ Schedule saved.");
                    } catch (IOException e) {
                        System.out.println("❌ Error saving schedule.");
                    }
                    break;

                case 2:
                    if (schedules.isEmpty()) {
                        System.out.println("No schedules found.");
                    } else {
                        for (Schedule s : schedules) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 0);
    }

}


