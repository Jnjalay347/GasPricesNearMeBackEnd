# Pre-requisites
- PostgreSQL 18.2
  • https://www.enterprisedb.com/downloads/postgres-postgresql-downloads
- Postman application
  • https://www.postman.com/downloads/

# Installation
- Download both applications
- Find the PostgreSQL folder on your local machine and boot up the pgAdmin4 app
- Set up your PostgreSQL password & port number and store it, for later reference
- For Postman app, go through the steps/process setting up account and opening the program

# Initial Set-up
- Open up the gpnm_database program via Android Studio
- Locate application.properties file
- Enter your actual PostgreSQL password into the field marked "password="
- If the the Run/Debug Configurations are greyed out, do the following:
  - Edit Configurations
  - Add New Configuration
  - Configure as follows:
    - java 21
    - demo.main
    - com.example.ApplicationKt
    - gpnm_database
  - Then, click Apply and Okay.
- You should be able to run the program now.

# Running the Program
- Run the gpnm_database program via Android Studio
- Find out where your
- Open up Postman app
- In the search bar field (it should say GET initially), type and enter:
  • http://localhost:8080/stations
    OR
  • http://localhost:8080/reports
- You can replace 8080 with whatever your actual port number is, from earlier

# Miscellaneous
- If there's any questions, feel free to ask me directly.
- I'll update this document, on an as-needed basis.