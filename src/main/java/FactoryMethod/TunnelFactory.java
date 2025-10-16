package FactoryMethod;
  public class TunnelFactory implements ConstructionFactoryInterface{
    public ConstructionInterface construct(){
      return new Tunnel();
    }
  }