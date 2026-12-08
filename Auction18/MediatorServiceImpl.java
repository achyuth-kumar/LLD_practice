import java.util.List;

public class MediatorServiceImpl implements Mediator{
    List<Colleugoue> players;
    String playerName;
    public MediatorServiceImpl(List<Colleugoue> players) {
        this.players = players;
    }


    @Override
    public void placeBid(String playerName) {
        this.playerName=playerName;
        System.out.println(playerName+" : placed bid");
    }

    @Override
    public void sendNotification() {
        for(Colleugoue player : players) {
            if(!this.playerName.equals(player.getName())) {
                player.receiveNotification();
            }
        }
    }
}
