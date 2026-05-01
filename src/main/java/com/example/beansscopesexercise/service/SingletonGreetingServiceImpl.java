package com.example.beansscopesexercise.service;

import org.springframework.stereotype.Service;

@Service("singletonGreetingService")
public class SingletonGreetingServiceImpl extends AbstractGreetingServiceImpl{
}
