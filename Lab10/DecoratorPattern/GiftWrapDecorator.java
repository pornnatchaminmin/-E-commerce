package DecoratorPattern;

import FactoryMethodPattern.Shipment;
import Datamodels.*;

public class GiftWrapDecorator extends ShipmentDecorator {

    private final Order order;

    public GiftWrapDecorator(Shipment wrappedShipment,Datamodels.Order order) {
        super(wrappedShipment);
        this.order = order;
    }

    @Override
    public String getInfo(){
        return super.getInfo() + " + Gift Wrap";
    }

    @Override
    public double getCost(){
        return super.getCost() + (order.getTotalPrice() * 0.10);
    }
    
}