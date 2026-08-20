# Employee Hadoop HBase Hive Project

## Overview

This project demonstrates a Big Data pipeline using Hadoop MapReduce, HBase, and Hive.

The employee data is initially stored in a CSV file. A Java MapReduce program reads the CSV data and stores the records in an HBase table. Hive is then connected to the existing HBase table through an external Hive table, allowing the data to be queried using Hive SQL.

## Architecture

CSV
↓
Hadoop MapReduce
↓
HBase
↓
Hive External Table
↓
Hive SQL Queries

## Technologies

- Hadoop
- HDFS
- MapReduce
- HBase
- Hive
- Java
- Linux
- Git/GitHub

## Input Data

The input file is:

`data/employees.csv`

Example records:

```text
101,John,Engineering,75000
102,Priya,Marketing,65000
103,Wei,Engineering,80000
104,Ana,Sales,60000
105,Omar,Marketing,67000
