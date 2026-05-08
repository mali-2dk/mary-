package xust.demo.stu.domain;

public class Student {
    private String no;      // 学号
    private String name;    // 姓名
    private String gender;  // 性别
    private Integer age;    // 年龄
    private String dept;    // 所在系

    public String getNo() { return no; }
    public void setNo(String no) { this.no = no; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }

    @Override
    public String toString() {
        return "{\"no\":\"" + no + "\",\"name\":\"" + name + 
               "\",\"gender\":\"" + gender + "\",\"age\":" + age + 
               ",\"dept\":\"" + dept + "\"}";
    }
}