package HeaderExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Receiver {
    public static void main(String args[])throws Exception{
        ConnectionFactory cf= new ConnectionFactory();
        cf.setHost("localhost");
        Connection cn=cf.newConnection();
        Channel ch=cn.createChannel();
        final String EXCHANGE_NAME="logs-headers";
        final String QueueName="header";
        ch.queueDeclare(QueueName,false,false,false,null);
        Map<String,Object> bindingHeaders= new HashMap<>();
        bindingHeaders.put("x-match","all");
        bindingHeaders.put("format","pdf");
        bindingHeaders.put("type","report");

        ch.queueBind(QueueName,EXCHANGE_NAME,"",bindingHeaders);
        System.out.println("waiting for messages");

        DeliverCallback deliverCallback = (consumerTag, delivery)->{
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            System.out.println("Received message"+ message);
        };
        ch.basicConsume(QueueName,true,deliverCallback,consumerTag->{});
    }

}
