package xust.demo.course.domain;

public class Course {
    private String cno;      // 课程号
    private String cname;    // 课程名
    private Double credit;   // 学分
    private Integer hours;   // 学时

    public String getCno() { return cno; }
    public void setCno(String cno) { this.cno = cno; }

    public String getCname() { return cname; }
    public void setCname(String cname) { this.cname = cname; }

    public Double getCredit() { return credit; }
    public void setCredit(Double credit) { this.credit = credit; }

    public Integer getHours() { return hours; }
    public void setHours(Integer hours) { this.hours = hours; }

    @Override
    public String toString() {
        return "{\"cno\":\"" + cno + "\",\"cname\":\"" + cname +
               "\",\"credit\":" + credit + ",\"hours\":" + hours + "}";
    }
}