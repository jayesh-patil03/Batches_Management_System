package com.marvellous.MarvellousFullStackProtal.Controller;

import com.marvellous.MarvellousFullStackProtal.Entity.BatchEntry;
import com.marvellous.MarvellousFullStackProtal.Service.BatchEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/batches")
public class BatchEntryController
{
    // Dependancy injection - bean is provided automatically from IOC container by spring
    @Autowired
    private BatchEntryService batchEntryService;

    // Read -> GET
    // http://localhost:8080/batches
    @GetMapping()
    // return type is object of response - ? is becoz , ektar bhetel nahitar nhi
    public ResponseEntity<?> getAll()
    {
        List<BatchEntry> alldata = batchEntryService.getAll();

        if( (alldata != null)  &&  (!alldata.isEmpty()) )
        {
            return new ResponseEntity<>(alldata, HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }



    // Read -> GET -> for specific -> get by id
    // http://localhost:8080/batches/id/11
    @GetMapping("/id/{myid}")
    public ResponseEntity<BatchEntry> getBatchEntryByid(@PathVariable ObjectId myid)
    {
        Optional<BatchEntry> batchEntry = batchEntryService.findById(myid);

        if(batchEntry.isPresent())
        {
            return new ResponseEntity<BatchEntry>(batchEntry.get(), HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<BatchEntry>(HttpStatus.NOT_FOUND);
        }
    }



    // Create -> POST
    // http://localhost:8080/batches
    @PostMapping
    public ResponseEntity<BatchEntry> createEntry(@RequestBody BatchEntry myentry)
    {
        try
        {
            batchEntryService.saveEntry(myentry);
            return new ResponseEntity<BatchEntry>(myentry, HttpStatus.CREATED);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    // UPDATE -> PUT
    @PutMapping("/id/{myid}")
    public ResponseEntity<?> updateEntryById(@PathVariable ObjectId myid, @RequestBody BatchEntry myentry)
    {
        BatchEntry old = batchEntryService.findById(myid).orElse(null);

        if(old != null)
        {
            old.setName(myentry.getName());
            old.setFees(myentry.getFees());
            batchEntryService.saveEntry(old);

            return  new ResponseEntity<>(old, HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    // DELETE -> delete by id
    @DeleteMapping("/id/{myid}")
    public ResponseEntity<?> deleteEntryById(@PathVariable ObjectId myid)
    {
        batchEntryService.deleteById(myid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
