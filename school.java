import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;

class SchoolManagement {
    // state of the class
    public String SchoolName;
    public String Address;
    public String ContactNumber;
    public String MediumOfStudy;
    // relationships
    
    // AGGREGATION
    private List<ClassRoom> classRooms;
    private List<Lab> labs;
    private List<Employee> employees;
    private Playground playground;
    private NoticeBoard noticeBoard;
    private List<Student> students; 
    private List<Bus> buses;
    // COMPOSITION 
    private List<Department> departments;
    // ASSOCIATION 
    private Auditorium auditorium;
    
    //Constractor
    public SchoolManagement(String schoolName, String address, String contactNumber, String mediumOfStudy) {
        this.SchoolName = schoolName;
        this.Address = address;
        this.ContactNumber = contactNumber;
        this.MediumOfStudy = mediumOfStudy;

        this.classRooms = new ArrayList<>();
        this.labs = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.students = new ArrayList<>();
        this.buses = new ArrayList<>();
        this.departments = new ArrayList<>();
    }
    public void initialize(Auditorium auditorium, Playground playground, NoticeBoard noticeBoard, List<Employee> employees, List<ClassRoom> classRooms, List<Lab> labs) {
        this.auditorium = auditorium;
        this.playground = playground;
        this.noticeBoard = noticeBoard;
        this.employees = employees;
        this.classRooms = classRooms;
        this.labs = labs;

    }
    //Methods

    public boolean IsOpen() {
        LocalTime now = LocalTime.now();
        LocalTime openTime = LocalTime.of(7, 30); 
        LocalTime closeTime = LocalTime.of(20, 0); 

        return now.isAfter(openTime) && now.isBefore(closeTime);
    }  
    
    public void SchoolDitails(){
        System.out.println("School Details");
        System.out.println("Name: " + this.SchoolName);
        System.out.println("Address: " + this.Address);
        System.out.println("Contact: " + this.ContactNumber);
        System.out.println("Medium: " + this.MediumOfStudy);
        System.out.println("Departments:");
        for(Department d : departments) d.DepartmentDetails();
        
        System.out.println("Lab");
        if(labs != null) for(Lab l : labs) l.LabDetails();
    }
        
    private Student findStudent(String id){
        for (Student s : students){
            if(s.StudentID.equals(id))
            return s;
        }
        return null;
    }
    private Teacher findTeacher(String id) {
    for (Employee e : employees) {
        if (e.employeeId.equals(id) && e instanceof Teacher) {
            return (Teacher) e;
        }
    }
    return null;    
    }
    private ClassRoom findClassroom(String id) {
        for (ClassRoom c : classRooms) {
            if (c.ClassID.equals(id)) {
                return c;
            }
        }
        return null;
    }
    public void addDepartment(Department d) {
        this.departments.add(d);
    }
    
    
    
    //Interface for managing school 

    public void runSchool(){
        Scanner input = new Scanner(System.in);
        String choice;
        boolean running = true;
        do {
            System.out.println("Welcome to " + SchoolName + " Management System");
            System.out.println("A - Bus Management");
            System.out.println("B - Studnet Management");
            System.out.println("C - Employee Management");
            System.out.println("D - Class Management");
            System.out.println("E - Notice Management");
            System.out.println("F - Auditorium");
            System.out.println("H - School Details");
            System.out.println("G - Exit");
            System.out.print("Enter your choice: ");
        
            choice = input.nextLine();
            choice = choice.toUpperCase();
            switch (choice) {
                case "A":
                    manageBus(input);
                break;
                case "B":
                    managestudent(input); 
                break;
                case "C":
                    manageEmployee(input);
                break;
                case "D":
                    manageClass(input);
                   break;
                case "E":
                    manageNotice(input);
                   break;
                case "F":
                    manageAuditorium(input);
                    break;
                case "H":
                    SchoolDitails();
                    break;
                case "G":
                    running = false;
                    System.out.println("Exiting School. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                
            }


        }
        while(running == true);

    }
    private Bus findBus(String id) {
        for (Bus bus : buses) {
            if (bus.busId.equals(id)) {
                return bus;
            }
        }
        return null;
    }

    private void manageBus(Scanner input) {
        boolean Return = false;
        while(!Return) {
            System.out.println("Bus Management:");
            System.out.println("1. Add Bus");
            System.out.println("2. Show Bus Details");
            System.out.println("3. Show Seats");
            System.out.println("4. Go back");
            System.out.print("Choice: ");
            String ch = input.nextLine();
            switch (ch) {
                case "1":
                    System.out.print("Bus ID: "); 
                    String bid = input.nextLine();

                    System.out.print("Driver ID: "); 
                    String did = input.nextLine();

                    System.out.print("Bus Number: "); 
                    String bnum = input.nextLine();

                    System.out.print("Capacity: "); 
                    int cap = Integer.parseInt(input.nextLine());

                    buses.add(new Bus(bid, did, new ArrayList<>(), bnum, cap));
                    System.out.println("Bus added.");
                    break;
                case "2":
                    System.out.print("Enter Bus ID: ");
                    Bus b = findBus(input.nextLine());
                    if(b != null)
                         b.BusDetails(); 
                    else 
                        System.out.println("Bus not found.");
                    break;
                case "3":
                    System.out.print("Enter Bus ID: ");
                    Bus p = findBus(input.nextLine());
                    if(p != null) 
                        p.ShowSeats(); 
                    else 
                        System.out.println("Bus not found.");
                    break;
                case "4":
                    Return = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    private void managestudent(Scanner input) {
         boolean back = false;
       
        while(!back) {
            System.out.println("Student Management:");
            System.out.println("1. Add Student");
            System.out.println("2. Show Student Details");
            System.out.println("3. Pay Fee");
            System.out.println("4. Go back");
            System.out.print("Choice: ");
            String choice = input.nextLine();
            
            switch (choice) {
                case "1":
                    System.out.print("Student ID: ");
                    String sid = input.nextLine();

                    System.out.print("Student Name: ");
                    String sname = input.nextLine();

                    System.out.print("Class ID: ");
                    String cid = input.nextLine();

                    System.out.print("Section: ");
                    String section = input.nextLine();

                    System.out.print("Bus ID (if you want or leave it blank): ");
                    String busId = input.nextLine();
                    if (busId.isEmpty()) {
                        busId = null;
                    }
                    students.add(new Student(sid, sname, cid, section, busId));
                    System.out.println("Student added.");
                    break;
                case "2":
                    System.out.print("Enter Student ID: ");
                    Student student = findStudent(input.nextLine());
                    if (student != null) {
                        student.StudentDetails();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case "3":
                    System.out.print("Enter Student ID: ");
                    Student stud = findStudent(input.nextLine());
                    if (stud != null) {
                        System.out.print("Enter amount to pay: ");
                        double amount = Double.parseDouble(input.nextLine());
                        stud.PayFees(amount);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case "4":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                
        
            }  
        }
    }
    // Employee management: add/list helpers and submenus
    private void addEmployee(Employee e) {
        employees.add(e);
    }

    private void listEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }
        for (Employee e : employees) {
            e.EmployeeDetails();
        }
    }

    private SupportStaff findSupportStaff(String id) {
        for (Employee e : employees) {
            if (e.employeeId.equals(id) && e instanceof SupportStaff) {
                return (SupportStaff) e;
            }
        }
        return null;
    }

    private void manageEmployee(Scanner input) {
        boolean back = false;
        while(!back) {
            System.out.println("Employee Management");
            System.out.println("1. Add Teacher");
            System.out.println("2. Add Support Staff");
            System.out.println("3. List Employees");
            System.out.println("4. Submenus (Teacher/Support Staff)");
            System.out.println("5. Go back");
            System.out.print("Choice: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Teacher ID: ");
                    String tid = input.nextLine();
                    System.out.print("Name: ");
                    String tname = input.nextLine();
                    System.out.print("Salary: ");
                    double tsal = Double.parseDouble(input.nextLine());
                    System.out.print("Department ID: ");
                    String tdept = input.nextLine();
                    addEmployee(new Teacher(tid, tname, tsal, tdept));
                    System.out.println("Teacher added.");
                    break;
                case "2":
                    System.out.print("Support Staff ID: ");
                    String sid = input.nextLine();
                    System.out.print("Name: ");
                    String sname = input.nextLine();
                    System.out.print("Salary: ");
                    double ssal = Double.parseDouble(input.nextLine());
                    System.out.print("Department ID: ");
                    String sdept = input.nextLine();
                    System.out.print("Role: ");
                    String role = input.nextLine();
                    addEmployee(new SupportStaff(sid, sname, ssal, sdept, role));
                    System.out.println("Support staff added.");
                    break;
                case "3":
                    listEmployees();
                    break;
                case "4":
                    manageEmployeeSubmenus(input);
                    break;
                case "5":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void manageEmployeeSubmenus(Scanner input) {
        boolean back = false;
        while(!back) {
            System.out.println("Employee Submenus");
            System.out.println("1- Teacher Submenu");
            System.out.println("2- Support Staff Submenu");
            System.out.println("3- Back");
            System.out.print("Choice: ");
            String choice = input.nextLine().trim();
            switch(choice) {
                case "1": manageTeacherSubMenu(input); break;
                case "2": manageSupportStaffSubMenu(input); break;
                case "3": back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void manageTeacherSubMenu(Scanner input) {
        boolean back = false;
        while(!back) {
            System.out.println("Teacher");
            System.out.println("1- Show Teacher Details");
            System.out.println("2- Receive Salary");
            System.out.println("3- Go back");
            System.out.print("Choice: ");
            String choice = input.nextLine().trim();

            if(choice.equals("3")) { back = true; continue; }

            System.out.print("Enter Teacher ID: ");
            Teacher t = findTeacher(input.nextLine());
            
            if (t != null) {
                if(choice.equals("1")) t.EmployeeDetails();
                else if(choice.equals("2")) t.ReceiveSalary();
            } else {
                System.out.println("Teacher not found.");
            }
        }
    }

    private void manageSupportStaffSubMenu(Scanner input) {
        boolean back = false;
        while(!back) {
            System.out.println("Support Staff");
            System.out.println("1- Show Support Staff Details");
            System.out.println("2- Receive Salary");
            System.out.println("3- Go back");
            System.out.print("Choice: ");
            String choice = input.nextLine().trim();

            if(choice.equals("3")) { 
                back = true; 
                continue;
             }

            System.out.print("Enter Staff ID: ");
            SupportStaff staff = findSupportStaff(input.nextLine());
            
            if (staff != null) {
                if(choice.equals("1")) staff.EmployeeDetails();
                else if(choice.equals("2")) staff.ReceiveSalary();
            } else {
                System.out.println("Support Staff not found.");
            }
        }
    }

    private void manageNotice(Scanner input) {
        boolean back = false;
        while(!back) {
            System.out.println("Notice Management");
            System.out.println("1- Show Notices");
            System.out.println("2- Add Notice");
            System.out.println("3- Go back");
            System.out.print("Choice: ");
            String ch = input.nextLine().trim();
            switch(ch) {
                case "1":
                    if (noticeBoard != null) noticeBoard.Display();
                    else System.out.println("No notice board configured.");
                    break;
                case "2":
                    System.out.print("Enter notice content: ");
                    String content = input.nextLine();
                    if (noticeBoard == null) noticeBoard = new NoticeBoard("Admin");
                    noticeBoard.AddContent(content);
                    break;
                case "3": back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // Auditorium management
    private void manageAuditorium(Scanner input) {
        boolean back = false;
        while(!back) {
            System.out.println("Auditorium");
            System.out.println("1- Book Auditorium");
            System.out.println("2- Show Event Details");
            System.out.println("3- Go back");
            System.out.print("Choice: ");
            String ch = input.nextLine().trim();
            switch(ch) {
                case "1":
                    if (auditorium == null) { System.out.println("No auditorium configured."); break; }
                    System.out.print("Event name: ");
                    String event = input.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = input.nextLine();
                    System.out.print("Time (HH:MM): ");
                    String time = input.nextLine();
                    System.out.print("Seats to book: ");
                    int seats = Integer.parseInt(input.nextLine());
                    auditorium.BookAuditorium(event, LocalDate.parse(date), java.time.LocalTime.parse(time), seats);
                    break;
                case "2":
                    if (auditorium != null) auditorium.EventDetails();
                    else System.out.println("No auditorium configured.");
                    break;
                case "3": back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }


    private void manageClass(Scanner input) {
        boolean Return = false;
        System.out.print("Enter Class ID to manage: ");
        String cId = input.nextLine();
        ClassRoom room = findClassroom(cId);
        if (room == null) {
            System.out.println("No classes available to manage.");
            return;
        }
        
        do {
        System.out.println("Managing Class: " + room.ClassName );
        System.out.println("1. Add Students");
        System.out.println("2. Assign Teacher");
        System.out.println("3. Show Details");
        System.out.println("4. Go back");
        System.out.print("Enter choice: ");
        String choice = input.nextLine(); 

         switch (choice) {
            
            case "1":
                
                System.out.print("Enter Student ID to add: ");
                String sId = input.nextLine();
                Student Student = findStudent(sId);
                if (Student != null){
                    room.addStudent(Student);
                    System.out.println("Student is added");
                }
                else{
                    System.out.println("Student not found");
                }
                break;

            
            case "2":
                
                System.out.print("Enter Teatcher ID to assign:");
                String tId = input.nextLine();
                Teacher t = findTeacher(tId);
                if (t != null){
                    room.addTeacher(t);
                    System.out.println("Teatcher assigned");
                }
                else{
                    System.out.println("Teatcher not found");
                }
                break;
            
            case "3":
                
                room.classDitails();
                break;
            
            case "4" :
                
                Return = true;
                break;

        } 
    }
    while (!Return);  
    }
}

class ClassRoom {
    // state of the class
    public String ClassID;
    public String ClassName;
    public String TeacherID;
    public int StudentCount;
    public String EquipmentID;
    public int SeatCount;
    // relationships
    
    //AGGREGATION
    private List<Student> students;
    private Teacher Teacher;
    private ClassEquipment Equipment;
   //Constractor

    public ClassRoom(String classID, String className, String teacherID, int studentCount, ClassEquipment equipment, int seatCount) {
        this.ClassID = classID;
        this.ClassName = className;
        this.TeacherID = teacherID;
        this.StudentCount = studentCount;
        this.SeatCount = seatCount;
        
        if (equipment != null) {
            this.Equipment = equipment;
            this.EquipmentID = equipment.equipmentId;
        } else {
            System.out.println("No equipment assigned");
        }
        
        this.students = new ArrayList<>();

    }
    //Methods
    public void addStudent(Student student) {
        students.add(student);
    }
    
    public void addTeacher(Teacher T) {
        this.Teacher = T;
        this.TeacherID = T.employeeId;
    }
    
    public void classDitails() {
        System.out.println("Class ID: " + ClassID);
        System.out.println("Class Name: " + ClassName);
        if (Teacher != null) {
            System.out.println("Teacher Name: " + Teacher.employeeName);
        }
        else System.out.println("Teacher not assigned");
        
        for (Student student : students) {
            System.out.println("Student Name: " + student.StudentName);
        }
        
        if (this.Equipment != null) {
            System.out.println("Equipment ID: " + this.Equipment.equipmentId);
            this.Equipment.EquipmentDetails();
        } else {
            System.out.println("Equipment not assigned");
        }
    }
}

class NoticeBoard {
    // state of the class
    public List<String> NewsList; 
    public String InchargeName;

    public NoticeBoard() {
        this.NewsList = new ArrayList<>();
    }

    public NoticeBoard(String inchargeName) {
        this.InchargeName = inchargeName;
        this.NewsList = new ArrayList<>();
    }

    // Methods
    public void Display() {
        System.out.println("--- Notice Board (" + InchargeName + ") ---");
        if (!NewsList.isEmpty()) {
            for (int i = 0; i < NewsList.size(); i++) {
                System.out.println((i + 1) + ". " + NewsList.get(i));
            }
        } else {
            System.out.println("No current notices.");
        }
    }

    public void AddContent(String content) {
        NewsList.add(content);
        System.out.println("Notice added: " + content.substring(0, Math.min(content.length(), 30)) + "...");
    }
}

class Auditorium {
    // state of the class
    public int TotalSeats;
    public int SeatsOccupied;
    public String EventName;
    public LocalDate EventDate;
    public LocalTime EventTime;

    public Auditorium() {
        this.TotalSeats = 0;
        this.SeatsOccupied = 0;
    }

    public Auditorium(int totalSeats) {
        this.TotalSeats = totalSeats;
        this.SeatsOccupied = 0;
    }

    // Methods
    public boolean BookAuditorium(String event, LocalDate date, LocalTime time, int seats) {
        if (seats <= 0 || seats > (TotalSeats - SeatsOccupied)) {
            System.out.println("Booking failed. Not enough available seats.");
            return false;
        }
        
        this.EventName = event;
        this.EventDate = date;
        this.EventTime = time;
        this.SeatsOccupied += seats;
        System.out.println("Auditorium booked for: " + event);
        return true;
    }

    public void EventDetails() {
        System.out.println("--- Auditorium Event Details ---");
        System.out.println("Current Event: " + (EventName != null ? EventName : "None"));
        System.out.println("Date: " + EventDate + ", Time: " + EventTime);
        DisplaySeats();
    }

    public void DisplaySeats() {
        int available = TotalSeats - SeatsOccupied;
        System.out.println("Total Seats: " + TotalSeats + ", Occupied: " + SeatsOccupied + ", Available: " + available);
    }
}


class Student {
    // state of the class
    public String StudentID;
    public String StudentName;
    public String ClassID;
    public String Section;
    public String BusID;
    // relationships

    public Student(String studentID, String studentName, String classID, String section, String busID) {
        this.StudentID = studentID;
        this.StudentName = studentName;
        this.ClassID = classID;
        this.Section = section;
        this.BusID = busID;
    }

    // Methods
    public void StudentDetails() {
        System.out.println("--- Student Details ---");
        System.out.println("ID: " + StudentID + ", Name: " + StudentName);
        System.out.println("Class: " + ClassID + " (" + Section + ")");
        if (BusID != null) {
            System.out.println("Bus ID: " + BusID);
        }
    }

    public void PayFees(double amount) {
        System.out.println(StudentName + " (ID: " + StudentID + ") paid fees: " + amount);
    }
}

class PrimarySchool extends Student {
    public PrimarySchool(String studentID, String studentName, String classID, String section, String busID) {
        super(studentID, studentName, classID, section, busID);
    }
}

class HighSchool extends Student {
    public HighSchool(String studentID, String studentName, String classID, String section, String busID) {
        super(studentID, studentName, classID, section, busID);
    }
}

class Department {
    // state of the class
    public String departmentID;
    public String departmentName;
    public String inchargeName;
    public List<String> memberList;

    public Department(String departmentID, String departmentName, String inchargeName) {
        this.departmentID = departmentID;
        this.departmentName = departmentName;
        this.inchargeName = inchargeName;
        this.memberList = new ArrayList<>();
    }
    public void addDepartment(){}
    
    // Methods
    public void DepartmentDetails() {
        System.out.println("Department Details:");
        System.out.println("ID: " + departmentID + ", Name: " + departmentName);
        System.out.println("Incharge: " + inchargeName);
        System.out.println("Member Count: " + memberList.size());
    }

    public void addMember(String employeeName) {
        memberList.add(employeeName);
    }
}

class Lab{
    // state of the class
    public String labId;
    public String inchargeId;
    public String labName;
    
    // relationships
    
    //COMPOSITION
    List<LabEquipment> labEquipments;
    
    //Constractor
    public Lab(String labId, String inchargeId, String labName) {
        this.labId = labId;
        this.inchargeId = inchargeId;
        this.labName = labName;
        this.labEquipments = new ArrayList<>();
    }
    public void addLabEquipment(LabEquipment equipment) {
        labEquipments.add(equipment);
    }
    public void LabDetails(){
        System.out.println("Lab details");
        System.out.println("lab id: " + labId);
        System.out.println("Incharge ID: " + inchargeId);
        System.out.println("Lab Name: " + labName);
    }
}

class Bus {
    public String busId;
    public String driverId;
    public List<String> areaList;
    public String busNumber;
    public int capacity;
    private int seatsOccupied = 0;
    //methods
    public void ShowSeats() {
        System.out.println("Total Capacity: " + capacity);
        System.out.println("Occupied: " + seatsOccupied);
        System.out.println("Available: " + (capacity - seatsOccupied));
    }
    
    //Constructor
    public Bus() {
        this.areaList = new ArrayList<>();
    }
    public Bus(String busId, String driverId, List<String> areaList, String busNumber, int capacity) {
        this.busId = busId;
        this.driverId = driverId;
        this.areaList = areaList;
        this.busNumber = busNumber;
        this.capacity = capacity;
        
    }

    public void BusDetails() {
        System.out.println("Bus ID: " + busId);
        System.out.println("Driver ID: " + driverId);
        System.out.println("Bus Number: " + busNumber);
        System.out.println("Capacity: " + capacity);
        if (areaList != null) {
            if(areaList != null) System.out.println("Areas: " + areaList);
        } else {
            System.out.println("Areas Covered: None");
        }
    }
}

class Playground {
    // state of the class
    public String area;
    public String classId;
    //methods
    public Playground() {
        this.area = "";
    }

    public Playground(String area) {
        this.area = area;
    }

    public void scheduleSportsEvent(String eventName, LocalDate date, LocalTime time) {
        System.out.println("Scheduled sports event: " + eventName + " on " + date + " at " + time);
    }

    public boolean IsOccupied() {
        if (classId != null) {
            System.out.println("Playground (" + area + ") is occupied by Class " + classId);
            return true;
        }
        System.out.println("Playground (" + area + ") is free.");
        return false;
    }
    
    public void setOccupied(String classId) {
        this.classId = classId;
    }
}

class Employee {
    // state of the class
    public String employeeId;
    public String employeeName;
    public double salary;
    public String departmentID;

    //constractor
    public Employee(String id , String name, double salary, String departmentID){
        this.employeeId = id;
        this.employeeName = name;
        this.salary = salary;
        this.departmentID = departmentID;
    }

    // Methods
    public void EmployeeDetails() {
        System.out.println("--- Employee Details ---");
        System.out.println("ID: " + employeeId + ", Name: " + employeeName);
        System.out.println("Salary: " + salary + ", Dept ID: " + departmentID);
    }

    public void CheckIn() {
        System.out.println(employeeName + " checked in at: " + LocalTime.now());
    }

    public void ReceiveSalary() {
        System.out.println(employeeName + " received salary of: " + salary);
    }
}
class Teacher extends Employee {

    // relationships
    
    //AGGREGATION
    public List<Student> students;

    //constractor
    public Teacher(String id , String name, double salary, String departmentID){
        super(id , name, salary, departmentID);
        this.students = new ArrayList<>();
    }

    @Override
    public void EmployeeDetails() {
        super.EmployeeDetails();
        System.out.println("Role: Teacher | Students Taught: " + students.size());
    }
}

class SupportStaff extends Employee {
    // state of the class
    public String role;
    //constractor
    public SupportStaff(String id , String name, double salary, String departmentID, String role){
        super(id , name, salary, departmentID);
        this.role = role;
    }

    @Override
    public void EmployeeDetails() {
        super.EmployeeDetails();
        System.out.println("Role: Support Staff (" + role + ")");
    }
}

abstract class Equipment {
    // state of the class
    public String equipmentId;
    public double cost;
    
    //methods
    public Equipment(String equipmentId, double cost) {
        this.equipmentId = equipmentId;
        this.cost = cost;
    }

    public abstract void EquipmentDetails();

    public void PurshaseEquipment(double amount) {
        System.out.println("Purchased equipment worth: " + equipmentId + " for amount: " + amount);
    }
    public void RpairEquipment(String issue) {
        System.out.println("Repairing equipment: " + equipmentId + " for issue: " + issue);
    }

}


class ClassEquipment extends Equipment {
    // state of the class
    public String ClassID;
    public int BenchCount;
    public int FanCount;
    public int LightCount;

   
//Constractor
    public ClassEquipment(String equipmentId, double cost, String classID, int benchCount, int fanCount, int lightCount) {
        super(equipmentId, cost);
        this.ClassID = classID;
        this.BenchCount = benchCount;
        this.FanCount = fanCount;
        this.LightCount = lightCount;
    }
    //methods    
    @Override
    public void EquipmentDetails() {
        System.out.println("Class Equipment Details:");
        System.out.println("Class ID: " + ClassID);
        System.out.println("Cost: " + cost);
        System.out.println("Bench Count: " + BenchCount);
        System.out.println("Fan Count: " + FanCount);
        System.out.println("Light Count: " + LightCount);
    }
    
}

class LabEquipment extends Equipment {
    // state of the class
    public String equipmentName;
    public int equipmentCount;
    
//Constractor
    public LabEquipment(String equipmentId, double cost, String equipmentName, int equipmentCount) {
        super(equipmentId, cost); 
        this.equipmentName = equipmentName;
        this.equipmentCount = equipmentCount;
    }
    //methods
    @Override
    public void EquipmentDetails() {
        System.out.println("--- Lab Equipment ---");
        System.out.println("Name: " + equipmentName);
        System.out.println("Count: " + equipmentCount);
    }
}


public class school {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String schoolName, address, contactNumber, mediumOfStudy;
        System.out.println("enter school name and anddress and contact number and medium of Study");
        System.out.print("Insert the school name: ");
        schoolName = input.nextLine();

        System.out.println();
        System.out.print("Insert the address: ");
        address = input.nextLine();

        System.out.println();
        System.out.println("Insert an contact number: ");
        contactNumber = input.nextLine();

        System.out.println();
        System.out.println("Insert the medium of study: ");
        mediumOfStudy = input.nextLine();
        SchoolManagement school = new SchoolManagement( schoolName, address, contactNumber, mediumOfStudy);
        
        System.out.print("Enter Auditorium number of seats: ");
        int seats = input.nextInt();
        
        input.nextLine(); // consume newline
        Auditorium auditorium = new Auditorium();
        auditorium.TotalSeats = seats;

        System.out.print("Enter Playground area/size: ");
        String area = input.nextLine();
        Playground mainplayground = new Playground();
        mainplayground.area = area;

        System.out.print("How many classrooms? ");
        int numClasses = input.nextInt();
        input.nextLine(); // Consume newline

        List<ClassRoom> classRooms = new ArrayList<>();
       
        for(int i = 0; i < numClasses  ; i++) {
            System.out.println("Enter details for Classroom " + (i+1));
            System.out.print("Enter Class ID: ");
            String classId = input.nextLine();

            System.out.print("Enter Class Name: ");
            String className = input.nextLine();

            System.out.print("Enter Seat Count: ");
            int seatCount = input.nextInt();
            input.nextLine(); // Consume newline

            System.out.print("Student Count: ");
            int studentCount = input.nextInt();
            input.nextLine(); // Consume newline

            System.out.println("Enter Class Equipment Details: ");
            System.out.print("Bench Count: ");
            int benches = input.nextInt();
            input.nextLine(); // Consume newline

            System.out.print("Fan Count: ");
            int fans = input.nextInt();
            input.nextLine(); // Consume newline

            System.out.print("Light Count: ");
            int lights = input.nextInt();
            input.nextLine(); // Consume newline
            
            ClassEquipment equipment = new ClassEquipment("EQ" + (i+1), 0, classId, benches, fans, lights);
            ClassRoom ClassRoom = new ClassRoom(classId, className, null, studentCount , equipment, seatCount);
            classRooms.add(ClassRoom);
        }
        
        List<Lab> labs = new ArrayList<>();
        List<Employee> employees = new ArrayList<>();
        
        System.out.print("How many Labs? ");
        int numLabs = Integer.parseInt(input.nextLine());
        for(int i=0; i < numLabs; i++) {
            System.out.println("- Lab " + (i+1));
            System.out.print("  Lab ID: ");
            String id = input.nextLine();

            System.out.print("  Lab Name: "); 
            String labName = input.nextLine();

            Lab lab = new Lab(id, "TBD", labName);
            
            System.out.print("  How many equipment types? ");
            int numEq = Integer.parseInt(input.nextLine());
            for(int j=0; j<numEq; j++) {
                System.out.print("    Name: ");
                String eqName = input.nextLine();

                System.out.print("    Count: ");
                int eqCount = Integer.parseInt(input.nextLine());
                lab.addLabEquipment(new LabEquipment("LE-"+j, 0, eqName, eqCount));
            }
            labs.add(lab);
        }
        System.out.print("How many Teachers? ");
        int numTech = input.nextInt();
        for(int i=0; i < numTech; i++) {
             System.out.println("- Teacher " + (i+1));
             System.out.print("  ID: "); String id = input.nextLine();
             System.out.print("  Name: "); String name = input.nextLine();
             System.out.print("  Salary: "); double sal = Double.parseDouble(input.nextLine());
             System.out.print("  Dept ID: "); String dept = input.nextLine();
             employees.add(new Teacher(id, name, sal, dept));
        }
        
        System.out.print("How many Support Staff? ");
        int numStaff = input.nextInt();
        for(int i=0; i < numStaff; i++) {
             System.out.println("- Staff " + (i+1));
             System.out.print("  ID: "); String id = input.nextLine();
             System.out.print("  Name: "); String name = input.nextLine();
             System.out.print("  Salary: "); double sal = Double.parseDouble(input.nextLine());
             System.out.print("  Dept ID: "); String dept = input.nextLine();
             System.out.print("  Role: "); String role = input.nextLine();
             employees.add(new SupportStaff(id, name, sal, dept, role));
        }

        System.out.print("How many Departments? ");
            int numDept = input.nextInt();
            for(int i=0; i<numDept; i++) {
            System.out.println("- Department " + (i+1));
            System.out.print("  ID: "); String id = input.nextLine();
            System.out.print("  Name: "); String dname = input.nextLine();
            System.out.print("  Incharge Name: "); String head = input.nextLine();
            school.addDepartment(new Department(id, dname, head));
        }

        NoticeBoard noticeBoard = new NoticeBoard();
        school.initialize(auditorium, mainplayground, noticeBoard, employees, classRooms, labs );
        school.runSchool();
        input.close();
    }
}
