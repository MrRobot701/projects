package chapter18.pseudoJINIClone.client;

import chapter18.pseudoJINIClone.Service;
import chapter18.pseudoJINIClone.ServiceServer;

import javax.swing.*;
import java.awt.*;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServiceBrowser {

    public static final String SERVER_IP = "127.0.0.1";

    private JPanel mainPanel;
    private JComboBox<Object> serviceList;
    private ServiceServer server;

    public ServiceBrowser() {
        buildGui();
    }

    public void buildGui() {
        JFrame frame = new JFrame("RMI Browser");
        mainPanel = new JPanel();
        frame.getContentPane().add(BorderLayout.CENTER, mainPanel);

        Object[] services = getServiceList();
        serviceList = new JComboBox<>(services);
        serviceList.addActionListener(e -> {
            Object selection = serviceList.getSelectedItem();
            loadService(selection);
        });

        frame.getContentPane().add(BorderLayout.NORTH, serviceList);
        frame.setSize(500, 500);
        frame.setVisible(true);
    }

    private Object[] getServiceList() {
        Object[] services = null;
        setUpSystemProperties();
        try {
            Registry registry = LocateRegistry.getRegistry(SERVER_IP);
            server = (ServiceServer) registry.lookup("serviceServer");
            services = server.getServiceList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return services;
    }

    private void setUpSystemProperties() {
        String serverClassPath = "file:///C:/Users/andre/IdeaProjects/javaSendBox/out/production/headFirstJava/";
        System.setProperty("java.rmi.server.codebase", serverClassPath);

        String securityPath = getClass().getResource("/security/security.policy").getPath();
        System.setProperty("java.security.policy", securityPath);

        if (System.getSecurityManager() == null) {
            System.setSecurityManager(new SecurityManager());
        }
    }

    private void loadService(Object serviceSelection) {
        try {
            Service service = server.getService(serviceSelection);

            mainPanel.removeAll();
            mainPanel.add(service.getGuiPanel());
            mainPanel.validate();
            mainPanel.repaint();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ServiceBrowser();
    }
}
