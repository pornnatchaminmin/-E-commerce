package ObserverPattern;

import Datamodels.Order;

public interface OrderObserver {
    void update(Order order);
}