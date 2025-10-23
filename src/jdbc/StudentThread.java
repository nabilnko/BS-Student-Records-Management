package jdbc;

public class StudentThread extends Thread {
    private StudentDAO dao;
    private String action;

    public StudentThread(StudentDAO dao, String action) {
        this.dao = dao;
        this.action = action;
    }

    @Override
    public void run() {
        try {
            switch (action) {
                case "add" -> dao.addStudent("John Doe", 20, "A");
                case "view" -> dao.viewStudents();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

