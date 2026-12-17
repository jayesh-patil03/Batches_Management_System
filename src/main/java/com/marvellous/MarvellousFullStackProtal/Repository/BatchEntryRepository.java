package com.marvellous.MarvellousFullStackProtal.Repository;

import com.marvellous.MarvellousFullStackProtal.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

// bean(object) is not created becoz it is interface.
public interface BatchEntryRepository extends MongoRepository<BatchEntry,ObjectId>
{
    // Nothing
}
