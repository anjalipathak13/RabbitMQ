package DefaultExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

public class Receiver {
    public static void main(String[] args) throws Exception{
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setHost("localhost");
        String queueName="task";
        Connection connection = connectionFactory.newConnection();
        Channel channel= connection.createChannel();
        channel.queueDeclare(queueName,false,false,false,null);
        System.out.println("waiting for messages");

        DeliverCallback deliverCallback = (consumerTag, delivery)->{
                String message=new String(delivery.getBody(),"UTF-8");
                System.out.println("Received "+ message);
        };
            channel.basicConsume(queueName,true,deliverCallback,consumerTag->{});

    }
}
