
package company;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class CEO {
    
    private String login;
    private String password;
    
    private List<Employee> employees;
    private List<Project> projects;
    private List<Report> reports; 
    
    public CEO(String login,String password){
        this.login = login;
        this.password = password;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
        this.reports = new ArrayList<>();
    }
    
    public void addProject(Project project){
        projects.add(project);
    }
    
    public void assignEmployee(Employee employee){
        employees.add(employee);
    }
    
    public void addReport(Report report){
        reports.add(report);
    }
    
    public String getLogin(){
        return this.login;
    }
    
    public String getPassword(){
        return this.password;
    }
    
    public List<Employee> getEmployees(){
        return this.employees;
    }
    
    public List<Project> getProjects(){
        return this.projects;
    }
    
    public List<Report> getReorts(){
        return this.reports;
    }
    
    public void setLogin(String login){
        this.login = login;
    }
     
    public void setPassword(String password){
        this.password = password;
    }
    
    
}
