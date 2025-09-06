package TopicExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

import java.nio.charset.StandardCharsets;

public class Receiver {
    public static void main(String args[])throws Exception{
        ConnectionFactory cf = new ConnectionFactory();
        cf.setHost("localhost");
        Connection cn = cf.newConnection();
        Channel ch=cn.createChannel();
        String EXCHANGE_NAME="logs-topic";
        String queueName= "queue";
        ch.queueDeclare(queueName,false,false,false,null);
        ch.queueBind(queueName,EXCHANGE_NAME,"payment.card.*");
        System.out.println("waiting for messages");
        DeliverCallback deliverCallback = (consumerTag, delivery)->{
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            System.out.println("Received message"+message);
        };
        ch.basicConsume(queueName,true,deliverCallback,consumerTag->{});


    }
}
