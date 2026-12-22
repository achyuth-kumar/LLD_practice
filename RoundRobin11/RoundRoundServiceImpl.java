import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class RoundRoundServiceImpl implements RoundRobin{
    List<String> servers;
    AtomicInteger index;

    public RoundRoundServiceImpl(List<String> servers, AtomicInteger index) {
        this.servers = servers;
        this.index = index;
    }

    @Override
    public String getNextServer() {
        Integer pos=index.incrementAndGet()%servers.size();
        return servers.get(pos);
    }
}
