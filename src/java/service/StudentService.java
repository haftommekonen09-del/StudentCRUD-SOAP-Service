/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author Haftom
 */
import dao.StudentDAO;
import model.Student;

import javax.jws.WebService;
import javax.jws.WebMethod;
import java.util.List;

@WebService
public class StudentService {

    StudentDAO dao = new StudentDAO();

    @WebMethod
    public String addStudent(String name, String dept) {
        if (name == null || dept == null) {
            return "Invalid input";
        }

        return dao.addStudent(name, dept)
                ? "Student added successfully"
                : "Failed to add student";
    }

    @WebMethod
    public Student[] getStudents() {
        List<Student> list = dao.getStudents();
        return list.toArray(new Student[0]); // 🔥 SOAP SAFE
    }

    @WebMethod
    public String updateStudent(int id, String name, String dept) {
        return dao.updateStudent(id, name, dept)
                ? "Updated successfully"
                : "Update failed";
    }

    @WebMethod
    public String deleteStudent(int id) {
        return dao.deleteStudent(id)
                ? "Deleted successfully"
                : "Delete failed";
    }
}