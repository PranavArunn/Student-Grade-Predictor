package org.example.Studentpredictor;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import weka.classifiers.Classifier;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.SerializationHelper;

import java.io.InputStream;

@Service
public class PredictionService {
    private final Classifier model;
    private final Instances header;

    public PredictionService() throws Exception {
        try(InputStream in = new ClassPathResource("student-model.bin").getInputStream()){
            Object[] saved = SerializationHelper.readAll(in);
            model = (Classifier) saved[0];
            header = (Instances) saved[1];

        }
    }

    public String predict(PredictRequest request) throws Exception{
        Instance student = new DenseInstance(header.numAttributes());
        student.setDataset(header);
        student.setValue(0, request.studyHours());
        student.setValue(1, request.attendance());
        student.setValue(2, request.participation());

        int index = (int) model.classifyInstance(student);
        return header.classAttribute().value(index);


    }



}
