package com.advanced.annotation;


import java.lang.reflect.Method;

public class AnnotationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {

            Class<DeveloperInfo> cls = DeveloperInfo.class;

            if (cls.isAnnotationPresent(Developer.class)) {

                Developer developer = cls.getAnnotation(Developer.class);

                System.out.println("Developer Name : " + developer.name());

            }

            DeveloperInfo info = new DeveloperInfo();

            info.display();

            info.callMethod();

        } catch (Exception e) {

            e.printStackTrace();

        }

	}

}
