package DirectExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

import java.nio.charset.StandardCharsets;

public class Receiver {
    public static void main(String arge[])throws Exception{
        ConnectionFactory cf= new ConnectionFactory();
        cf.setHost("localhost");
        Connection cn=cf.newConnection();
        Channel ch= cn.createChannel();
        final String EXCHANGE_NAME="payment";
        final String ROUTING_KEY="card";
        final String QUEUE_NAME="pay";
        ch.queueDeclare(QUEUE_NAME,false,false,false,null);
        ch.queueBind(QUEUE_NAME,EXCHANGE_NAME,ROUTING_KEY);
        System.out.println("waiting for messages");

        int noOfConsumer=3;
        for(int i=0;i<3;i++){
            int consumerId=i;
            DeliverCallback delivercallback = (consumerTag, delivery) -> {
                String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
                System.out.println("Received " + consumerId+" "+message);
            };
            ch.basicConsume(QUEUE_NAME, true, delivercallback, consumerTag -> {});
            System.out.println("Consumer " + consumerId + " is now listening");
        }
    }
}
