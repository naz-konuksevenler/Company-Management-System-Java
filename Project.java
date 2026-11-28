
package company;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class Project {
    
    private int id;
    private List<Integer> taskId;
    private List<Integer> access; 
    private String name;
    
    public Project(int id, List<Integer> taskId, List<Integer> access, String name){
        this.id = id;
        this.taskId = new ArrayList<>(taskId);
        this.access = new ArrayList<>(access); 
        this.name = name;
    }
    
    public int getId(){
        return id;
    }
    
    public String getName(){
        return name;
    }
    
    public List<Integer> getTaskId(){
        return taskId;
    }
    
    public List<Integer> getAccess(){
        return access;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setTaskId(List<Integer> taskId){
        this.taskId = taskId;
    }
    
    public void setAccess(List<Integer> access){
        this.access = access;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public void addTask(int taskId){
        this.taskId.add(taskId);
    }
    
    public void addAccess(int employeeId){
        this.access.add(employeeId);
    }
}
