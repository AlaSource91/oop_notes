import java.util.ArrayList;
import java.util.List;

 interface Observer {

    void update(String message);
}

 class Subject{

    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer){
        observers.add(observer);
    }

    public void notify(String message){
        for (Observer observer : observers){
            observer.update(message);
        }
    }

 }
