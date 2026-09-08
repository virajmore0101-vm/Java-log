import java.io.*;
class FileWriteDemo {
    public static void main(String args[]) {
        try {
            FileWriter fw = new FileWriter("student.txt");
            fw.write("Name: Rahul\n");
            fw.write("Roll No: 25\n");
            fw.write("Branch: AI & DS");
            fw.close();
            System.out.println("Data written successfully.");
        }
        catch(IOException e) {
            System.out.println("Error: " + e);
        }
    }
}