package FactoryMethod;

import FactoryMethod.ConstructionFactoryInterface;
import FactoryMethod.ConstructionInterface;

public class BridgeFactory implements ConstructionFactoryInterface {
  public ConstructionInterface construct() {
    return new Bridge();
  }
}