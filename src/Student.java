public class Student {
  private Integer id;
  private String name;
  private String group;
  private Double averageScore;
  private Boolean isActive;

    @Override
    public String toString() {
        return "Student{" +
                "averageScore=" + averageScore +
                ", isActive=" + isActive +
                ", group='" + group + '\'' +
                ", name='" + name + '\'' +
                ", id=" + id +
                '}';
    }

    public Student(Integer id, String name, String group, Double averageScore, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.group = group;
        this.averageScore = averageScore;
        this.isActive = isActive;
    }

    public Student() {
    }

    public String getName() {
        return name;
    }

    public Integer getId() {
        return id;
    }

    public String getGroup() {
        return group;
    }

    public Double getAverageScore(double averageScore) {
        return averageScore;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public void setAverageScore(Double averageScore) {
        this.averageScore = averageScore;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public void deactivateStudent() {
        isActive = false;
    }


}
