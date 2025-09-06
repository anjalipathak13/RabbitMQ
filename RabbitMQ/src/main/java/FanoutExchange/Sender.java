package FanoutExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Sender {
    public static void main(String args[]) {
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setHost("localhost");
        try (Connection cn = connectionFactory.newConnection();
             Channel channel = cn.createChannel()) {
            final String EXCHANGE_NAME = "logs";
            channel.exchangeDeclare(EXCHANGE_NAME, "fanout");
            String message = "Done";
            channel.basicPublish(EXCHANGE_NAME, "", null, message.getBytes());
            System.out.println("message published");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
