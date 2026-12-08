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

public class Team {
    private String name;// שם הקבוצה
    private Student[] students;// קבוצת הסטודנטים
    private int count;// מספר הסטודנטים בקבוצה
    public Team(String name)
    {
        this.name = name;
        this.students = new Student[20];
        this.count = 0;
    }
    public String getName()
    {
        return name;
    }
    public Student[] getStudents() {
        return students;
    }
    public int getCount() {
        return count;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setStudents(Student[] students) {
        this.students = students;
    }

    public void setCount(int count) {
        this.count = count;
    }
    public int total(boolean exp)
    {
        int sum = 0;
        for (int i = 0; i < this.count; i++)
        {
            if (this.students[i].getExperience() == exp) {
                sum++;
            }
        }
        return sum;
    }
    public boolean canJoin(Student s)
    {
        if (this.count >= 20) // האם יש מקום בקבוצה
        {
            return false;
        }
        if (s.getGrade() == 10) // לכל היותר 5 תלמידים מכיתה יוד
        {
            int tenthGraders = 0;
            for (int i = 0; i < this.count; i++) {
                if (this.students[i].getGrade() == 10) {
                    tenthGraders++;
                }
            }
            if (tenthGraders >= 5) {
                return false;
            }
        }
        int withExp = this.total(true); //  האם יש רוב בקבוצה של בעלי ניסיון ברובוטיקה
        int withOutExp = this.total(false);
        if (s.getExperience()==true)
           withExp++;
        else
           withOutExp++;
        return (withExp > withOutExp);
    }
}
