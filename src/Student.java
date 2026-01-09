public class Student
{
     private String name;
     private int age;
     private String gpa;

     public Student(String name, int age ,String gpa)
     {
         this.name = name;
            this.age = age;
            this.gpa = gpa;

     }

     public void study()
     {
         System.out.println("" + name + " is studying.");
     }

     public String getName()
     {
         return this.name;
     }

     public String getGpa()
     {
         return this.gpa;
     }

     public int getAge()
     {
         return this.age;
     }

     public void setName()
     {
            this.name = name;
     }

        public void setAge()
        {
                this.age = age;
        }

        public void setGpa()
        {
                this.gpa = gpa;
        }
}
