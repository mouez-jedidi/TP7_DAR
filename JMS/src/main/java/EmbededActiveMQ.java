import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {
    
    public static void main(String[] args) throws Exception {
        
        BrokerService broker = new BrokerService();
        broker.setPersistent(false); 
        broker.setUseJmx(false); 
        String connectorUri = "tcp://0.0.0.0:61616"; 
        broker.addConnector(connectorUri); 
        broker.start();
        System.out.println("Broker ActiveMQ d\u00e9marr\u00e9 sur " + connectorUri);
        System.out.println("Appuyez sur Entr\u00e9e pour arr\u00eater le broker.");
        System.in.read(); 
        broker.stop();
        System.out.println("Broker ActiveMQ arr\u00eat\u00e9.");
    }
}