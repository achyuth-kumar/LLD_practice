import java.util.List;

public class ObservableServiceImpl implements Observable{
    List<Observer> observerList;

    public ObservableServiceImpl(List<Observer> observerList) {
        this.observerList = observerList;
    }


    @Override
    public void addItem() {
        System.out.println("Item added into cart");
    }

    @Override
    public void removeIem() {
        System.out.println("Item removed from cart");
    }

    @Override
    public void notifyMe() {
        for(Observer o : observerList) {
            o.update();
        }
    }
}
