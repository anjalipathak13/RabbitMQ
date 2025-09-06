package TopicExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Sender {
    public static void main(String args[]){
        ConnectionFactory cf= new ConnectionFactory();
        cf.setHost("localhost");
        try(Connection cn = cf.newConnection();
            Channel ch= cn.createChannel();
        ){
            final String EXCHANGE_NAME="logs-topic";
            ch.exchangeDeclare(EXCHANGE_NAME,"topic");
            String[] routingKeys = {
                    "payment.card.success",
                    "payment.card.failure",
                    "payment.upi.success",
                    "payment.upi.failure"
            };

            for(String routingKey : routingKeys)
            {
                String message = "Event for: " + routingKey;
                ch.basicPublish(EXCHANGE_NAME,routingKey,null,message.getBytes());
                System.out.println("Message sent with routing key: " + routingKey);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
