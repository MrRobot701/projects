package chapter18.simpleRmiExample.client;

import chapter18.simpleRmiExample.myInterface.MyRemote;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MyRemoteClient {

    public static final String URL = "127.0.0.1";

    public static void main(String[] args) {
        MyRemoteClient client = new MyRemoteClient();
        client.go();
    }

    public void goWithNaming() {
        try {
            MyRemote service = (MyRemote) Naming.lookup("rmi://"+URL+"/RemoteHello");
            String s = service.sayHello();
            System.out.println(s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void go() {
        /*if (System.getSecurityManager() == null) {
            System.setSecurityManager(new SecurityManager());
        }*/
        try {
            Registry registry = LocateRegistry.getRegistry(URL);
            MyRemote service = (MyRemote) registry.lookup("RemoteHello");
            String s = service.sayHello();
            System.out.println(s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
