package com.marvellous.MarvellousFullStackProtal.Entity;

// POJO (plane old java object) class - define schema of DB.

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "BatchDetails")
@Getter
@Setter
public class BatchEntry
{
    private ObjectId id;
    private String name;
    private int fees;
}
