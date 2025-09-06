package FanoutExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

import java.nio.charset.StandardCharsets;

public class Receiver {
    public static void main(String args[])throws Exception{
        ConnectionFactory cf= new ConnectionFactory();
        cf.setHost("localhost");
        Connection cn=cf.newConnection();
        Channel ch=cn.createChannel();
        final String EXCHANGE_NAME="logs";
        final String QueueName="logs1";
        ch.queueDeclare(QueueName,false,false,false,null);
        ch.queueBind(QueueName,EXCHANGE_NAME,"");
        System.out.println("waiting for messages");

        DeliverCallback deliveryCallback = (consumerTag, delivery)->{
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            System.out.println("Received message"+ message);
        };
        ch.basicConsume(QueueName,true,deliveryCallback,consumerTag->{});
    }
}
