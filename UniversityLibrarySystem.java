
class LibraryUser {
    String name;

    public LibraryUser(String name) {
        this.name = name;
    }

    public void logEntry() {
        System.out.println(name + " has entered the library.");
    }

    public void showInfo() {
        System.out.println("Library User: " + name);
    }
}


class Student extends LibraryUser {
    public Student(String name) {
        super(name);
    }

    public void showInfo() {
        System.out.println("Student: " + name + " | Can borrow books and access computers.");
    }
}


class Faculty extends LibraryUser {
    public Faculty(String name) {
        super(name);
    }

    public void showInfo() {
        System.out.println("Faculty: " + name + " | Can reserve books and access research databases.");
    }
}


class Guest extends LibraryUser {
    public Guest(String name) {
        super(name);
    }

    public void showInfo() {
        System.out.println("Guest: " + name + " | Can only browse books.");
    }
}


public class UniversityLibrarySystem {
    public static void main(String[] args) {
        
        LibraryUser[] users = {
            new Student("Alice"),
            new Faculty("Dr. Bob"),
            new Guest("Charlie")
        };

       
        for (LibraryUser user : users) {
            user.logEntry();    
            user.showInfo();    
            System.out.println("----------------------");
        }
    }
}
