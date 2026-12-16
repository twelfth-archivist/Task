public class Date implements Comparable<Date>{
    private int month;
    private int day;
    private int year;
    public Date(int month, int day, int year){
        this.month = month;
        this.day = day;
        this.year = year;
    }
    public void extend(int days){
        int[] longMonths = {1, 3, 5, 7, 8, 10, 12};
        int[] shortMonths = {4, 6, 9, 11};
        for(int i = 0; i < days; i++){
            if(search(longMonths, this.month) && this.day + 1 > 31){
                if(this.month == 12){
                    this.year++;
                    this.month = 1;
                }
                this.day = 1;
            }
            else if(search(shortMonths, this.month) && this.day + 1 > 30){
                this.month = 1;
                this.day = 1;
            }
            else if(this.month == 2 && this.day + 1 > 28){
                if(this.day != 29 && this.year % 4 == 0 && (this.year % 100 != 0 || this.year % 400 == 0)){
                    this.day++;
                }
                else{
                    this.month++;
                    this.day = 1;
                }
            }
            else{
                this.day++;
            }
        }
    }
    public void removeTime(int days){
        int[] longMonths = {1, 3, 5, 7, 8, 10, 12};
        int[] shortMonths = {4, 6, 9, 11};
        for(int i = 0; i < days; i++){
            if(this.month == 1 && this.day == 1){
                this.year--;
                this.month = 12;
                this.day = 31;
            }
            else if(search(longMonths, this.month - 1) && this.day == 1){
                this.month--;
                this.day = 31;
            }
            else if(search(shortMonths, this.month - 1) && this.day == 1){
                this.month--;
                this.day = 30;
            }
            else if(this.month - 1 == 2 && this.day == 1){
                this.month--;
                if(this.year % 4 == 0 && (this.year % 100 != 0 || this.year % 400 == 0)){
                    this.day = 29;
                }
                else{
                    this.day = 28;
                }
            }
            else{
                this.day--;
            }
        }
    }
    public String toString(){
        return month + "/" + day + "/" + year;
    }
    public int compareTo(Date other){
        if(this.year != other.year){
            return other.year - this.year;
        }
        else if(this.month != other.month){
            return other.month - this.month;
        }
        else{
            return other.day - this.day;
        }
    }
    private static boolean search(int[] arr, int val){
        for(int i : arr){
            if(i == val){
                return true;
            }
        }
        return false;
    }
}
