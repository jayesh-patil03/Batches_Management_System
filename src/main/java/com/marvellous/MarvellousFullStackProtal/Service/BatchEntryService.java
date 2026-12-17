package com.marvellous.MarvellousFullStackProtal.Service;

import com.marvellous.MarvellousFullStackProtal.Entity.BatchEntry;
import com.marvellous.MarvellousFullStackProtal.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService
{
    @Autowired
    private BatchEntryRepository batchEntryRepository;

    // C -> create -> POST
    // U -> Update -> PUT
    // Insert and update have same .save() method to make chnages in database
    public void saveEntry(BatchEntry batchEntry)
    {
        // .save is in-built method written in mongoRepository which is extend by BatchEntryRepository
        batchEntryRepository.save(batchEntry);
    }

    // R -> Read -> GET
    public List<BatchEntry> getAll()
    {
        return batchEntryRepository.findAll();
    }

    // R -> Read -> GET
    public Optional<BatchEntry> findById(ObjectId id)
    {
        return batchEntryRepository.findById(id);
    }

    // D -> Delete -> DELETE
    public void deleteById(ObjectId id)
    {
        batchEntryRepository.deleteById(id);
    }


}
