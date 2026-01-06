package chapter18.pseudoJINIClone.server.impl;

import chapter18.pseudoJINIClone.Service;
import chapter18.pseudoJINIClone.ServiceServer;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

public class ServiceServerImpl extends UnicastRemoteObject implements ServiceServer {

    private HashMap<Object, Service> serviceList;

    public ServiceServerImpl() throws RemoteException {
        setUpServices();
    }

    private void setUpServices() {
        serviceList = new HashMap<>();
        serviceList.put("DiceRollingService", new DiceService());
        serviceList.put("DayOfTheWeekService", new DayOfTheWeekService());
        serviceList.put("VisualMusicService", new MiniMusicService());
    }

    @Override
    public Object[] getServiceList() throws RemoteException {
        return serviceList.keySet().toArray();
    }

    @Override
    public Service getService(Object serviceKey) throws RemoteException {
        return serviceList.get(serviceKey);
    }

    public static void main (String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("serviceServer", new ServiceServerImpl());
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Remote service is running");
    }
}
