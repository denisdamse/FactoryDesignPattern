// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import FactoryMethod.BridgeFactory;
import FactoryMethod.ConstructionFactoryInterface;
import FactoryMethod.ConstructionInterface;


public class Main {
  public static void main(String[] args) {
    ConstructionFactoryInterface bridgeFactory = new BridgeFactory();
    ConstructionInterface bridge = bridgeFactory.construct();
    bridge.build();
  }
}