package Lesson2.ClassRoom;

import java.util.Scanner;

public class ClassRoom {
    private int roomNumber;
    private String teacherName;
    private long teacherPhoneNumber;
    private studentName[] studentNames;
    private int studentCount;

    public ClassRoom(int roomNumber, String teacherName, long teacherPhoneNumber, studentName[] studentNames, int studentCount) {
        setRoomNumber(roomNumber);
        setTeacherName(teacherName);
        this.teacherPhoneNumber = teacherPhoneNumber;
        this.studentNames = studentNames;
        this.studentCount = studentCount;
    }

    public ClassRoom() {

    }

    public void interactivelyProvide() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter teacher's Phone number: ");
        Long teacherPhoneNumber = scanner.nextLong();
        setTeacherPhoneNumber(teacherPhoneNumber);

        while (true) {
            System.out.print("Please enter teacher's name: ");
            String name = scanner.next();
            if (setTeacherName(name)) {
                break;
            }
        }

        while (true) {
            System.out.print("Please enter room number: ");
            int number = scanner.nextInt();
            if (setRoomNumber(number)) {
                break;
            }
        }
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean setRoomNumber(int roomNumber) {
        if (roomNumber > 0) {
            this.roomNumber = roomNumber;
            return true;
        } else {
            System.out.println("Please provide positive number");
            return false;
        }

    }

    public String getTeacherName() {
        return teacherName;
    }

    public boolean setTeacherName(String teacherName) {
        boolean containsDigit = false;
        for (int i = 0; i < teacherName.length(); i++) {
            if (Character.isDigit(teacherName.charAt(i))) {
                containsDigit = true;
                break;
            }
        }

        if (containsDigit) {
            System.out.println("Invalid Input!, digits are not allowed");
            return false;
        } else {
            this.teacherName = teacherName;
            return true;
        }
    }

    public long getTeacherPhoneNumber() {
        return teacherPhoneNumber;
    }

    public void setTeacherPhoneNumber(long teacherPhoneNumber) {
        this.teacherPhoneNumber = teacherPhoneNumber;
    }

    public studentName[] getStudentNames() {
        return studentNames;
    }

    public void setStudentNames(studentName[] studentNames) {
        this.studentNames = studentNames;
    }

    public static void main(String[] args) {
        ClassRoom classroom1 = new ClassRoom();
        classroom1.interactivelyProvide();
    }
}
