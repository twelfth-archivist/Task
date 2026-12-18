import java.util.LinkedList;
public class Storage {
    private LinkedList<Task> taskList;
    public TaskStorage(){
        taskList = new LinkedList<Task>();
    }
    public void addTask(String description, int priority, int month, int day, int year){
        Task add = new Task(description, priority, month, day, year);
        if(taskList.getFirst() == null || taskList.getFirst().compareTo(add) < 0){
            taskList.addFirst(add);
        }
        else{
            int i = 1;
            while(i < taskList.size() && taskList.get(i).compareTo(add) >= 0){
                i++;
            }
            taskList.add(i, add);
        }
    }
    public void editTaskPriority(int index, int newPriority){
        Task temp = taskList.get(index);
        taskList.remove(index);
        temp.setPriority(newPriority);
        this.addExistingTask(temp);
    }
    public void extendTaskDeadline(int index, int days){
        Task temp = taskList.get(index);
        taskList.remove(index);
        temp.extend(days);
        this.addExistingTask(temp);
    }
    public void removeTimeTask(int index, int days){
        Task temp = taskList.get(index);
        taskList.remove(index);
        temp.removeTime(days);
        this.addExistingTask(temp);
    }
    public void removeTask(int index){
        taskList.remove(index);
    }
    public Task getNext(){
        return taskList.get(0);
    }
    public String toString(){
        String total = "";
        for(Task t : taskList){
            total += t + "\n";
        }
        return total;
    }
    private void addExistingTask(Task add){
        if(taskList.getFirst() == null || taskList.getFirst().compareTo(add) < 0){
            taskList.addFirst(add);
        }
        else{
            int i = 1;
            while(i < taskList.size() && taskList.get(i).compareTo(add) >= 0){
                i++;
            }
            taskList.add(i, add);
        }
    }
}
