import org.apache.activemq.ActiveMQConnectionFactory;
import javax.jms.*; // Importe les classes JMS g\u00e9n\u00e9riques

public class JMSConsumer implements MessageListener {
    
    private static final String BROKER_URL = "tcp://localhost:61616"; 
    private static final String TOPIC_NAME = "salutation"; 
    private Connection connection;
    public JMSConsumer() throws JMSException {
        ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(BROKER_URL);
        connection = connectionFactory.createConnection();
        Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE); 
        Destination destination = session.createTopic(TOPIC_NAME);
        MessageConsumer consumer = session.createConsumer(destination);
        consumer.setMessageListener(this);
        connection.start();
        System.out.println("Consommateur d\u00e9marr\u00e9. En attente de messages sur le topic '" + TOPIC_NAME + "'...");
    }
    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof TextMessage) {
                TextMessage textMessage = (TextMessage) message;
                System.out.println("Message Re\u00e7u: " + textMessage.getText());
            } else {
                System.out.println("Message Re\u00e7u: " + message.getClass().getName());
            }
        } catch (JMSException e) {
            e.printStackTrace();
        }
    }

    public void close() throws JMSException {
        if (connection != null) {
            connection.close();
        }
    }

    public static void main(String[] args) throws JMSException, java.io.IOException {
        JMSConsumer consumer = new JMSConsumer();
        System.out.println("Appuyez sur Entr\u00e9e pour arr\u00eater le consommateur.");
        System.in.read(); 
        
        consumer.close();
        System.out.println("Consommateur arr\u00eat\u00e9.");
    }
}