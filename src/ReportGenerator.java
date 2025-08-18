import java.io.FileWriter;
import java.util.List;

public class ReportGenerator {
    public static boolean exportStudentsToCSV(List<Student> students, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("ID,Name,Age,Course,Grade\n");
            for (Student s : students) {
                writer.write(String.format("%d,%s,%d,%s,%s\n",
                        s.getId(), s.getName(), s.getAge(), s.getCourse(), s.getGrade()));
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
