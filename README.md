# 📖 README Assignment 1

	Name: Solos Lymkhanakhom 
	Student ID: 690755911
	Assignment: Assignment 1 Abstract Data
	“I wrote this code myself and did not use generative AI to produce any part of it.”

# 📄 Assignment 1: Sorting the Class List 
This assignment named #Assignment1 Sorting the Class List in subject "SE9541102 Abstract Data and Problem Solving"

This assignment reviews 
- Index and Position 
- Loops and Conditions
- Nested Loop 
- String handling (Comparison, Manipulation)
- IO handling (Scanner, File)
- StringTokenizer 
- Using Method 
- Basic Sort (Bubble Sort, Selection Sort, Insertion Sort)

The program Tutorial 2 aims to 
- Build a program for basic sort methods using .csv file
## 🖥️ How to compile the source code 
### 🗂️ Tutorial2 Folder
The assignment is in a folder named "Tutorial 2" which contain multiple files are
- [ ] #SourceCode:  Student.java
- [ ] #File : studentlist_953102_701000point.csv(example of *filename*)
- [ ] #Readme : README.Assignment1.md  

This ==🔵**files must be in the same folder**== or directory in order to compile and run the program. 
### 📝 Compile source code
To compile a source code using these program to compile the code by using following code. 
	⭐️ Windows: PowerShell 
	⭐️ MacOS: Terminal 

``` bash
# To compile java source code in Terminal 

javac Student.java

```

## 🖥️ How to run the source code 
After compile the source code, you can run the compiled code. Following code is an example to run a file name *studentlist_953102_701000point.csv*

There're 3 types of data that you can sort. 
1. **Student ID** using -n or --number argument 
2. **First name** using -f or --firstname argument 
3. **Last name** using -l or --lastname argument

Then typing *filename* argument after you typed which column you want to sort.
``` bash
# To run java code in Terminal 

# Student ID sorting
java Student -n studentlist_953102_701000point.csv
java Student --number studentlist_953102_701000point.csv 

# Student First name
java Student -f studentlist_953102_701000point.csv
java Student --firstname studentlist_953102_701000point.csv 

# Student ID sorting
java Student -l studentlist_953102_701000point.csv
java Student --lastname studentlist_953102_701000point.csv 
```

##### 📚Summary of argument

| **Sorting columns** | **Short version argument** | **Long version argument** |                      **Explanation**                      |
| :-----------------: | :------------------------: | :-----------------------: | :-------------------------------------------------------: |
|     Student ID      |           ``-n``           |       ``--number``        | Sorting student ID from smallest number to largest number |
|     First name      |           ``-f``           |      ``--firstname``      |               Sorting first name from A - Z               |
|      Last name      |           ``-l``           |      ``--lastname``       |               Sorting last name from A - Z                |
## 📝 Example of output 

🪪 Example of program using ==🔴Student ID== sorting argument 
using: ``java Student -n studentlist_953102_701000point.csv`` 

``` bash
# 📝 Example of output using ``java Student -n studentlist_953102_701000point.csv``: 

รายชื่อนักศึกษาที่ลงทะเบียนเรียน ภาคเรียนที่ 2 ปีการศึกษา 2569,,,,,,,,,

COURSE NO :,,953102,โหลดข้อมูลเมื่อ ,"4  ธ.ค. 2569 , 12:47:53",,,,,

TITLE :,,Abstract Data Type and Problem Solving,,,,,,,

SECTION (lec/lab) :,,701 / 000,,,,,,,

LECTURE :,,ปรีดิ์  เที่ยงบูรณธรรม,,,,,,,

DATE :,,..........................................................,,,,,,,

ที่,รหัสนักศึกษา,ชื่อ,นามสกุล,1,2,3,4,5,6

Student ID First Name Last Name

682115004 KANYAKORN SONGRATTANAKAJORN

692115001 KANOKPORN CHANTA

692115002 KRITSADAKON CHINAYA

692115003 KAWEERATANA CHANAPAYUCK

692115004 KANYANUT ROBCHANA

```

🕵️‍♀️ Example of program using ==🟡First Name== sorting argument 
using: ``java Student -f studentlist_953102_701000point.csv`` 

``` bash
# 📝 Example of output using ``java Student -f studentlist_953102_701000point.csv``: 

รายชื่อนักศึกษาที่ลงทะเบียนเรียน ภาคเรียนที่ 2 ปีการศึกษา 2569,,,,,,,,,

COURSE NO :,,953102,โหลดข้อมูลเมื่อ ,"4  ธ.ค. 2569 , 12:47:53",,,,,

TITLE :,,Abstract Data Type and Problem Solving,,,,,,,

SECTION (lec/lab) :,,701 / 000,,,,,,,

LECTURE :,,ปรีดิ์  เที่ยงบูรณธรรม,,,,,,,

DATE :,,..........................................................,,,,,,,

ที่,รหัสนักศึกษา,ชื่อ,นามสกุล,1,2,3,4,5,6

Student ID First Name Last Name

692115008 CHARUNEE CHAILERT

692115011 CHAYISARA PUNTANA

692115007 JAKKAPHONG RUAMMAHASAP

692115010 JIRATH THIMA

692115009 JIRATHEEP SUBSANOR
```

🧑‍💻 Example of program using ==🔵LastName== sorting argument 
using: ``java Student -l studentlist_953102_701000point.csv`` 

``` bash
# 📝 Example of output using ``java Student -l studentlist_953102_701000point.csv``: 

รายชื่อนักศึกษาที่ลงทะเบียนเรียน ภาคเรียนที่ 2 ปีการศึกษา 2569,,,,,,,,,

COURSE NO :,,953102,โหลดข้อมูลเมื่อ ,"4  ธ.ค. 2569 , 12:47:53",,,,,

TITLE :,,Abstract Data Type and Problem Solving,,,,,,,

SECTION (lec/lab) :,,701 / 000,,,,,,,

LECTURE :,,ปรีดิ์  เที่ยงบูรณธรรม,,,,,,,

DATE :,,..........................................................,,,,,,,

ที่,รหัสนักศึกษา,ชื่อ,นามสกุล,1,2,3,4,5,6

Student ID First Name Last Name

692115005 KANKAVEE ASSAWAKOWITWONG

692115008 CHARUNEE CHAILERT

692115027 PANAPAT CHAIPROM

692115003 KAWEERATANA CHANAPAYUCK

692115001 KANOKPORN CHANTA
```
#### Contact 
#E-mail : 690755911@cmu.ac.th 
