package DirectExchange;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Sender {
    public static void main(String args[])
    {
        ConnectionFactory cf=new ConnectionFactory();
        cf.setHost("localhost");
        try(Connection cn = cf.newConnection();
            Channel ch= cn.createChannel();
        ){
         final String EXCHANGE_NAME="payment";
         final String ROUTING_KEY="card";
         ch.exchangeDeclare(EXCHANGE_NAME,"direct");
         String message="Payment Done";
         ch.basicPublish(EXCHANGE_NAME,ROUTING_KEY,null,message.getBytes());
         System.out.println("message published");
        }catch(Exception e)
        {

        }
    }
}
