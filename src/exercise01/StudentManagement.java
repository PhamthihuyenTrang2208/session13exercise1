package exercise01;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.*;


public class StudentManagement {
    ArrayList<Students>students=new ArrayList<>();
    public void displayStudent(){
        try(Connection connection= DTB.getConnection()){
            CallableStatement callableStatement= connection.prepareCall("{Call get_all_students()}");
            ResultSet resultSet = callableStatement.executeQuery();
            while(resultSet.next()){
                Students student = new Students();
                student.setStudentId(resultSet.getInt("student_id"));
                student.setEmail(resultSet.getString("email"));
                student.setDateOfBirth(resultSet.getDate("date_of_birth").toLocalDate());
                student.setFullName(resultSet.getString("full_name"));
                students.add(student);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if(students.isEmpty()){
            JOptionPane.showMessageDialog(null,"Student not found");
        }
        else {
            System.out.printf("Student List: ", students);
        }}
        public void addStudent(Scanner scanner){
            Students student = new Students();
            student.setFullName(validate.getString(scanner,"Enter full Name: "));
            student.setEmail(validate.getString(scanner,"Enter email address: "));
            student.setDateOfBirth(validate.getLocalDate(scanner,"Enter date of birth: "));
            try(Connection connection= DTB.getConnection()){
                CallableStatement callableStatement= connection.prepareCall("Call add_Student");
                callableStatement.setString(1,student.getFullName());
                callableStatement.setDate(2,Date.valueOf(student.getDateOfBirth()));
                callableStatement.setString(3,student.getEmail());
                boolean rs=callableStatement.executeUpdate()>0;
                if(rs==true){
                    JOptionPane.showMessageDialog(null,"Student added successfully");

                }
                else{
                    JOptionPane.showMessageDialog(null,"Student not added successfully");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    public void deleteStudent(Scanner scanner) {
        int studentId = validate.getInt(scanner, "Enter student id want to be deleted : ");
        Students student = findById(studentId);
        if (student == null) {
            System.out.println("Student not found");
        }else {
            try (Connection connection = DTB.getConnection()) {
                CallableStatement callableStatement = connection.prepareCall("{call delete_student(?)}");
                callableStatement.setInt(1, studentId);
                boolean rs = callableStatement.executeUpdate() > 0;
                if (rs){
                    System.out.println("Xóa thành công !");
                }else {
                    System.out.println("Không thể xóa !");
                }
            }catch (Exception e) {
                System.out.println("Xóa thất bại !");
            }
        }
    }

    public Students findById(int studentId) {

        try (Connection connection = DTB.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("{call find_student_by_id(?)}");
            callableStatement.setInt(1, studentId);
            ResultSet resultSet = callableStatement.executeQuery();
            if (resultSet.next()) {
                Students student = new Students();
                student.setStudentId(resultSet.getInt("student_id"));
                student.setFullName(resultSet.getString("full_name"));
                student.setDateOfBirth(resultSet.getDate("date_of_birth").toLocalDate());
                student.setEmail(resultSet.getString("email"));
                return student ;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void searchStudentByName(Scanner scanner) {
        String search = validate.getString(scanner, "Enter student name want search : ");
        ArrayList<Students> students = new ArrayList<>();
        try (Connection connection = DTB.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("{call search_student_by_name(?)}");
            callableStatement.setString(1, search);
            ResultSet resultSet = callableStatement.executeQuery();
            while (resultSet.next()) {
                Students student = new Students();
                student.setStudentId(resultSet.getInt("student_id"));
                student.setEmail(resultSet.getString("email"));
                student.setDateOfBirth(resultSet.getDate("date_of_birth").toLocalDate());
                student.setFullName(resultSet.getString("full_name"));
                students.add(student);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (students.isEmpty()){
            System.out.println("Không tim thấy sinh viên nào có chứa tên : " + search);
        }else {
            System.out.println("Kết quả sau khi tìm kiếm với tên : " + search);
            for(Students student : students){
                student.display();
            }
        }
    }

    public void updateStudent(Scanner scanner) {
        int id = validate.getInt(scanner, "Enter student id want to be updated : ");
        Students oldStudent = findById(id);
        if (oldStudent == null) {
            System.out.println("Student not found");
        }else {
            Students student = new Students();
            student.setStudentId(oldStudent.getStudentId());
            student.setFullName(validate.getString(scanner, "Enter full name : "));
            student.setEmail(validate.getString(scanner, "Enter email : "));
            student.setDateOfBirth(validate.getLocalDate(scanner, "Enter date of birth (dd/mm/yyyy) : "));
            try (Connection connection = DTB.getConnection()) {
                CallableStatement callableStatement = connection.prepareCall("{call update_student(?,?,?,?)}");
                callableStatement.setInt(1, student.getStudentId());
                callableStatement.setString(2, student.getFullName());
                callableStatement.setDate(3, Date.valueOf(student.getDateOfBirth()));
                callableStatement.setString(4, student.getEmail());
                boolean rs = callableStatement.executeUpdate() > 0;
                if (rs) {
                    System.out.println("Student has been updated");
                }else {
                    System.out.println("Student has not been updated");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }


    }
}
