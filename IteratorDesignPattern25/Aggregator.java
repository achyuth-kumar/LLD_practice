import org.w3c.dom.Text;

import java.util.List;

public interface Aggregator {
    public BookIteratorServiceImpl createAggregator(List<TextBook> bookList);
}
