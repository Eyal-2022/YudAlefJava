// מחלקה של תלמיד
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
//מחלקה של כיתה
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
    public boolean addStudent(Student s) // מוסיפה תלמיד לקבוצה אם ניתן, מעדכנת את count ומחזירה true. אחרת מחזירה false
    {
        if (this.canJoin(s)) {
            this.students[this.count] = s;
            this.count++;
            return true;
        }
        return false;
    }
}
// מחלקה של טסטר
public class Test1
{
    public static void main(String[] args)
    {
        Student s1 = new Student("Dana", 10, true);
        Student s2 = new Student("Ron", 11, false);
        Student s3 = new Student("Noa", 12, true);
        Student s4 = s1;
        Student s5 = null;
        Team t1 = new Team("Alpha");
        Team t2 = new Team("Beta");
        Team t3 = t1;
        t1.getStudents()[0] = s1;
        t1.getStudents()[1] = s2;
        t1.getStudents()[2] = s3;
        t1.setCount(3);
        t2.getStudents()[0] = s4;
        t2.getStudents()[1] = new Student("Gal", 11, true);
        t2.setCount(2);
        s4.setGrade(11);
        s2.setExperience(true);
        t3.setName("Gamma");
        s5 = t2.getStudents()[1];
        s5.setGrade(12);
        s1 = null;
        System.out.println(s4.getGrade()); // 11
        System.out.println(t1.getName());  // Gama
        System.out.println(t3.getCount()); // 3
        System.out.println(t1.total(true));  // 3
        System.out.println(t2.total(false));  // 0
        System.out.println(t2.getStudents()[1].getGrade());  // 12
        System.out.println(t1.getStudents()[0] ==t2.getStudents()[0]); // true
        System.out.println(commonGrade(t1,t2,10)); //  false
        printExperienceNames(t1);
        t1.addStudent(s2);
        printExperienceNames(t1);
    }
    public static boolean commonGrade(Team t1, Team t2, int grade) {
        int count1 = 0;
        Student[] arr1 = t1.getStudents();
        for (int i = 0; i < t1.getCount(); i++) {
            if (arr1[i].getGrade() == grade) {
                count1++;
            }
        }

        int count2 = 0;
        Student[] arr2 = t2.getStudents();
        for (int i = 0; i < t2.getCount(); i++) {
            if (arr2[i].getGrade() == grade) {
                count2++;
            }
        }

        return (count1 == count2) && (count1 >= 1);
    }
    public static void printExperienceNames(Team t) // תדפיס את שמותיהם של כל התלמידים בקבוצה שיש להם ניסיון קודם בתחום הרובוטיקה
    {
        Student[] arr = t.getStudents();
        for (int i = 0; i < t.getCount(); i++) {
            if (arr[i].getExperience())
            {
                System.out.println(arr[i].getName());
            }
        }
    }
}

