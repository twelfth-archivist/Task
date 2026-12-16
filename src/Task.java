public class Task implements Comparable<Task>{
    private String description;
    private int priority;
    private Date deadline;
    public Task(String description, int priority, int month, int day, int year){
        this.description = description;
        this.priority = priority;
        this.deadline = new Date(month, day, year);
    }
    public int compareTo(Task other){
        if(this.priority != other.priority){
            return this.priority - other.priority;
        }
        else{
            return this.deadline.compareTo(other.deadline);
        }
    }
    public void extend(int days){
        deadline.extend(days);
    }
    public void removeTime(int days){
        deadline.extend(days);
    }
    public void setPriority(int priority){
        this.priority = priority;
    }
    public int getPriority(){
        return priority;
    }
    public String toString(){
        return description + ": " + priority + "\n" + "Due: " + deadline.toString();
    }
}
