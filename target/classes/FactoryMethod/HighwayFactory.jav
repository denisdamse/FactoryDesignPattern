package FactoryMethod
  public class HighwayFactory implements ConstructionFactoryInterface{
    public ConstructionInterface construct(){
      return new Highway();
    }
  }