### REST API test application*

The REST API test application demonstrates BDD and test automation techniques using Serenity BDD.

*Setting up your environment*

To run this app, you will need JDK 17 or higher, Maven and Git.

You will also need a modern Java IDE such as IntelliJ IDE (this is our recommendation - the free Community Edition will do fine). Make sure that the bundled Cucumber for Java plugin is enabled.

You can also use Postman to experiment with the REST end points -https://restful-api.dev/

Now clone this project to your local machine (you will need to setup a Github account if you do not already have one):

`git clone https://github.com/kristinazhurbenko/natwesttest.git` 

*Running the tests*

You can run the full test suite by running `mvn clean verify`.

*Test reports*

_target/site/serenity/index.html_

*Helpful Links*

Developer platform: https://restful-api.dev/

Serenity BDD: https://serenity-bdd.github.io/docs/tutorials/rest-api-testing

RestAssured: https://rest-assured.io/

