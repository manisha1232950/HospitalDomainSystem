package com.hospitaldomainsystemproject.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException{
  private String resourceName;
        private String fieldName;
        private Object  fieldValue;

    //constructor using field
        public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
            //this is the message
            super(String.format("%s not found with %s : %s",resourceName, fieldName, fieldValue));
            this.resourceName = resourceName;
            this.fieldName = fieldName;
            this.fieldValue = fieldValue;
        }
}

