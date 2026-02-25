package com.practice.bean_scopes.beans;


import org.springframework.stereotype.Component;

@Component
public class SingletonBean {

    private final String instanceId;

    public SingletonBean() {
        this.instanceId = String.valueOf(System.identityHashCode(this));
        System.out.println("Singleton created with id: "+instanceId);

    }
    public String getInstanceId(){
        return instanceId;
    }
}
