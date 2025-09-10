package DecoratorPattern;
import FactoryMethodPattern.Shipment;

public class InsuranceDecorator extends ShipmentDecorator {
    
    public InsuranceDecorator(Shipment wrappedShipment) {
        super(wrappedShipment);
    }

    public String getInfo(){
        return super.getInfo() + " + Gift Wrapped";
    }

    public double getCost(){
        return super.getCost() + 50.0;
    }
}
