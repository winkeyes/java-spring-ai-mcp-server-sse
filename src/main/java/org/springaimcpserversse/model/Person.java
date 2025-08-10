package org.springaimcpserversse.model;

import java.io.Serializable;

public record Person (String name, String email, int balance, String account)implements Serializable {


}
