public class Student
{
    private String name;
    private int grade;// כיתה י-יב
    private boolean experience;// האם יש לתלמיד ניסיון ברובוטיקה
    public Student(String name, int grade, boolean experience)
    {
        this.name = name;
        this.grade = grade;
        this.experience = experience;
    }
    public String getName()
    {
        return name;
    }
    public int  getGrade()
    {
        return grade;
    }
    public boolean getExperience()
    {
        return experience;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setGrade(int grade)
    {
        this.grade = grade;
    }
    public void setExperience(boolean experience)
    {
        this.experience = experience;
    }
}
