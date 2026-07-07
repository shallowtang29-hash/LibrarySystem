package model;

import java.sql.Date;

public class BorrowRecord {
    private long id;
    private long readerId;
    private long bookId;
    private Date borrowDate;
    private Date dueDate;
    private Date returnDate;
    private int status; // 0-借出 1-归还 2-逾期

    public BorrowRecord() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getReaderId() { return readerId; }
    public void setReaderId(long readerId) { this.readerId = readerId; }

    public long getBookId() { return bookId; }
    public void setBookId(long bookId) { this.bookId = bookId; }

    public Date getBorrowDate() { return borrowDate; }
    public void setBorrowDate(Date borrowDate) { this.borrowDate = borrowDate; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public boolean isReturned() {
        return status == 1;
    }

    @Override
    public String toString() {
        return "BorrowRecord{" +
                "readerId=" + readerId +
                ", bookId=" + bookId +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", status=" + status +
                '}';
    }
}