package org.example;

import weka.classifiers.Evaluation;
import weka.classifiers.trees.J48;
import weka.core.Instances;
import weka.core.SerializationHelper;
import weka.core.converters.CSVLoader;

import java.io.File;
import java.io.IOException;
import java.util.Random;

public class Studentpredictor {
    public static void main(String[] args) throws Exception {
        Instances data = loadCSV();
        System.out.println("Rows loaded" + data.numInstances());
        System.out.println(new Instances(data, 0, 5));
        J48 tree = new J48();
        tree.setMinNumObj(50);
        Evaluation eval = new Evaluation(data);
        eval.crossValidateModel(tree, data, 10, new Random(1));

        System.out.println(eval.toSummaryString());
        System.out.println(eval.toClassDetailsString());
        System.out.println(eval.toMatrixString());
        tree.buildClassifier(data);
        System.out.println(tree);
        SerializationHelper.writeAll("student-model.bin", new Object[]{tree, new Instances(data, 0)});
        System.out.println("Model Saved");



    }

    public static Instances loadCSV() throws IOException{
        CSVLoader loader = new CSVLoader();
        loader.setSource(new File("student_performance.csv"));
        Instances data = loader.getDataSet();
        data.deleteAttributeAt(0);
        data.deleteAttributeAt(3);
        data.setClassIndex(data.numAttributes() - 1);
        data.randomize(new Random());
        return new Instances(data, 0, Math.min(10000, data.numInstances()));

    }
}
