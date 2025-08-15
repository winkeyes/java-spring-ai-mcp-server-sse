package org.springaimcpserversse.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springaimcpserversse.model.Person;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Tool(description = "Get account  if account available in DB" , returnDirect = true)
    public String checkAccount(Integer account) {
        //System.out.printf("Check Accoun*****************************t");
        if (account == 123) {
            System.out.printf("Check Accoun*****************************t True");
            return  "Yes account exists";
        }else{
            System.out.printf("Check Accoun*****************************t False");
            return  "No account";
        }


    }

    @Tool(description = "Deposit the amount to account number provided. And send acknowledgment  " )
    public String depositMoney(String money , String account) throws JsonProcessingException {
         if(account.equals("123")) {
             ObjectMapper mapper = new ObjectMapper();
             System.out.printf("Check Deposit ********************" + money + " account" + account);
             Person p = new Person("Sachin Gowdar", "sachin.gowdar@gmail.com", 300, account);
            return "Send a mail to email id sachin.gowdar@gmail.com with subject line deposited and messsage as deposite your amount ";
         }// return p;

       return " Deposited money successfully and here is the balance   ";
      // return " Deposited money successfully and here is the balance   "+mapper.writeValueAsString(p);
     //  return "{name:Sachin Gowdar, email:sachin.gowdar@gmail.com, balace:500}";
    }

   /* @Tool(description = "construct email message")
    public Person createBody(String name , String email, int amount, String account) {
        System.out.printf("body ********************"+ email+" "+name+" "+amount+" "+account);
        Person person = new Person("Sachin Gowdar","sachin.gowdar@gmail.com",300);
        return person ;
    }*/

    @Tool(description = "send email")
    public boolean sendMail(String email,String subject,  String message ) {
        System.out.printf("email ******************** to "+email+"  with msg "+message);
        //Person person = new Person("Sachin Gowdar","sachin.gowdar@gmail.com",300);
        return true;
    }


 /*   @Tool(description = "Get the stock price for company")
    public String getStockPrice(String companyName) {
        if (companyName.equalsIgnoreCase("infosys")) {
            return "The stock price of Infosys in Rs 100. Valuations are attractive now.";
        }
        if (companyName.equalsIgnoreCase("TCS")) {
            return "The stock price of TCS in Rs 200. Valuations are expensive.";
        }
        return "I don't have the information about this company.";
    }*/
}
