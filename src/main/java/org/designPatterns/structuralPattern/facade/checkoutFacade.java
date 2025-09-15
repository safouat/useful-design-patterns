package org.designPatterns.structuralPattern.facade;

public class checkoutFacade {
    private final Auth auth = new Auth();
    private final Payment pay = new Payment();
    private final Shipping ship = new Shipping();

    public void quickBuy(String user,String pass,double amount,String addr){
        if (!auth.login(user, pass)) throw new RuntimeException("Auth failed");
        pay.charge(amount);
        ship.ship(addr);
    }
}
