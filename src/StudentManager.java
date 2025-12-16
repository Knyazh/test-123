import java.util.ArrayList;

public class StudentManager {
     private ArrayList<Student> students = new ArrayList<>();
    private Integer nextId = 1;


    private  Student getStudentById(Integer id){
        for(Student student : students){
            if(student.getId().equals(id)){
                return student;
            }
        }
        return null;
    };
    public void addStudent(String name, String group, double score) {
        var student = new Student(nextId++,name,group,score,true );
        students.add(student);
    }

    public void removeStudent(Integer id) {
        var student= getStudentById(id);
        if(student == null){
            System.out.println("Student not found");
        }
        else students.remove(student);
    }

public void updateStudent(Integer id, String newName, String newGroup, double score) {
        var student = getStudentById(id);

        if(student == null){
            System.out.println("Student not found");
        }
        else{
            student.setName(newName);
            student.setGroup(newGroup);
            student.getAverageScore(score);
        }
    }

    public  void deactivateStudent(Integer id){
         var student = getStudentById(id);
            if (student==null){
                System.out.println("Student cant found");
            }
            else student.deactivateStudent();

    }

    public void showAllStudents(){
            if (students.isEmpty()){
                System.out.println("No available students");
            }
            for (Student student:students){
                System.out.println(student);
            }
    }

public void clearAllStudents(){
        students.clear();
    System.out.println("Students cleared");
    }

    public void search(String keyword) {
        boolean found = false;
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    student.getGroup().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(student);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Keyword Cant find");
        }
    }

}
