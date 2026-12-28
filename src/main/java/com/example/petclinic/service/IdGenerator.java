package com.example.petclinic.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.bson.Document;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class IdGenerator {


    private final MongoTemplate mongo;

    public IdGenerator(MongoTemplate mongo){
        this.mongo =mongo;
    }

    public String nextId(String prefix){
        Document counter = mongo.findAndModify(
                Query.query(Criteria.where("_id").is(prefix)),
                new Update().inc("seq",1),
                FindAndModifyOptions.options().upsert(true).returnNew(true),
                Document.class,"counters");
        return prefix + String.format("%05d", counter.getInteger("seq"));
    }
};
