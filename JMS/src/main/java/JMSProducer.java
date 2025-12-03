import org.apache.activemq.ActiveMQConnectionFactory;
import javax.jms.*; // Importe les classes JMS g\u00e9n\u00e9riques

public class JMSProducer {
    
    private static final String BROKER_URL = "tcp://localhost:61616"; // URL du Broker [cite: 110, 127]
    private static final String TOPIC_NAME = "salutation"; // Nom du Topic/Destination [cite: 117, 130]

    public static void main(String[] args) throws JMSException {      
        ConnectionFactory connectionFactory = null;
        Connection connection = null;
        Session session = null;        
        try {
            connectionFactory = new ActiveMQConnectionFactory(BROKER_URL);            
            connection = connectionFactory.createConnection();
            connection.start();            
            session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);             
            Destination destination = session.createTopic(TOPIC_NAME);            
            MessageProducer producer = session.createProducer(destination);            
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);           
            String expeditorName = "Moez jedidi";
            TextMessage message = session.createTextMessage("Hello World! From: " + expeditorName);            
            producer.send(message);           
            session.commit();             
            System.out.println("Message envoy\u00e9 au topic '" + TOPIC_NAME + "': " + message.getText());           
        } catch (JMSException e) {
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
            if (connection != null) connection.close();
        }
    }
}