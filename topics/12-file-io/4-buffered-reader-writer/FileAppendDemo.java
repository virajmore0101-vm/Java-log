import java.io.*;
class FileAppendDemo {
    public static void main(String args[]) {
        try {
            FileWriter fw = new FileWriter("student.txt", true);
            fw.write("\nMarks: 85");
            fw.write("\nResult: Pass");
            fw.close();
            System.out.println("Data appended successfully.");
        }
        catch(IOException e) {
            System.out.println("Error: " + e);
        }
    }
}