package model;

public class Reader {
    private long id;
    private String readerNo;
    private String name;
    private String gender;
    private String phone;
    private String email;
    private int maxBorrow;
    private int status; // 1-正常 0-禁用

    public Reader() {}

    public Reader(String readerNo, String name, String gender) {
        this.readerNo = readerNo;
        this.name = name;
        this.gender = gender;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getReaderNo() { return readerNo; }
    public void setReaderNo(String readerNo) { this.readerNo = readerNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getMaxBorrow() { return maxBorrow; }
    public void setMaxBorrow(int maxBorrow) { this.maxBorrow = maxBorrow; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    @Override
    public String toString() {
        return readerNo + " - " + name;
    }
}