package core;

import java.util.UUID;

public class Customer {
    private final String id = UUID.randomUUID().toString();
    private final String name;

    public Customer(String name){ this.name = name; }
    public String getId(){ return id; }
    public String getName(){ return name; }
}
