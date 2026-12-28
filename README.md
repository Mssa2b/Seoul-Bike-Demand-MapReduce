# Seoul Bike Demand Analysis Using Hadoop MapReduce

## Project Overview
This project analyses hourly bicycle rental demand in Seoul using Java MapReduce and Hadoop HDFS.

## Software Environment
- Oracle VM VirtualBox
- Cloudera QuickStart 5.13
- Hadoop 2.6.0
- Java 7
- Microsoft Excel

## Dataset
- Records: 8,760
- Columns: 14
- Format: CSV

## Project Files
- BikeDemandMapper.java: Extracts hour and rental count.
- BikeDemandReducer.java: Calculates hourly average rentals.
- BikeDemandDriver.java: Configures and executes the MapReduce job.
- SeoulBikeData(1).csv: Original dataset.
- SeoulBikeData_clean.csv: UTF-8 encoded dataset.
- hourly_demand.csv: MapReduce results.

## Execution Commands

### Compile Java Files
```bash
mkdir -p classes
javac -cp "$(hadoop classpath)" -d classes *.java
jar -cvf seoulbike-mapreduce.jar -C classes .
```

### Upload Dataset to HDFS
```bash
hdfs dfs -mkdir -p /user/cloudera/seoulbike/input
hdfs dfs -put SeoulBikeData_clean.csv /user/cloudera/seoulbike/input/
```

### Run MapReduce
```bash
hadoop jar seoulbike-mapreduce.jar BikeDemandDriver \
/user/cloudera/seoulbike/input \
/user/cloudera/seoulbike/output
```

### View Results
```bash
hdfs dfs -cat /user/cloudera/seoulbike/output/part-r-00000
```

## Results
- Processed records: 8,760
- Output records: 24
- Peak rental hour: 18:00 (1,502.93 bikes)
- Lowest rental hour: 04:00 (132.59 bikes)

## Dataset Source and License
Easwaramoorthy, S. (2020). Seoul Bike Sharing Demand.
UCI Machine Learning Repository.

https://doi.org/10.24432/C5F62R

Dataset license: CC BY 4.0.
https://creativecommons.org/licenses/by/4.0/

The cleaned dataset was converted from Windows-1252 to UTF-8 encoding.
