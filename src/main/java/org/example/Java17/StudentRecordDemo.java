package org.example.Java17;

class StudentRecordDemo {
    private final int id;
    private final String name;
    StudentRecordDemo(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public int Id() {
        return id;
    }
    public String Name() {
        return name;
    }
    @Override
    public String toString() {
        return "StudentRecordDemo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
