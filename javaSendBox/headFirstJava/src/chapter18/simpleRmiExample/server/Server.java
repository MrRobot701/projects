package chapter18.simpleRmiExample.server;

import chapter18.simpleRmiExample.myInterface.MyRemote;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        Server server = new Server();
        server.startProper();
    }

    public void startWithNaming() {
        try {
            MyRemote service = new MyRemoteImpl();
            Naming.bind("RemoteHello", service);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startProper() {
        /*if (System.getSecurityManager() == null) {
            System.setSecurityManager(new SecurityManager());
        }*/
        try {
            //this line is needed if the implementation doesn't extend UnicastRemoteObject
            //MyRemote stub = (MyRemote) UnicastRemoteObject.exportObject(new MyRemoteImpl(), 0);
            MyRemote stub = new MyRemoteImpl();
            Registry registry = LocateRegistry.getRegistry();
            registry.bind("RemoteHello", stub);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
