package day6;

public class Questions {

    public static void main(String[] args) {

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println(s1 == s2); // true
        System.out.println(s1 == s3); //false
        System.out.println(s1 .equals(s3)); //true


        /*
        - s1 == s2 returns true because both String literals reference the same object in the String Pool.
        - s1 == s3 returns false because the new keyword explicitly creates a separate String object.
        - s1.equals(s3) returns true because equals() compares String content rather than object identity.
         */

    }

    /*

        AI / Machine Learning (4 points)
        A bank wants to implement three AI systems:
        System	Business objective
        A	Predict whether a customer will default on a loan using historical labeled data.
        B	Group customers based on their spending behavior without predefined categories.
        C	Train an automated trading agent that receives rewards for profitable decisions and penalties for losses.
        Which type of machine learning would you use for each system and why?

        What is the fundamental difference between these three learning approaches?


        since we are using labeled data, for A i would use supervised learning specifically logistic regression
        for B I would use unsupervised learning specifically K-Means clustering, because there is no labeled data and
        the algorithm automatically discovers hidden patterns in customer spending
        for C I would use Reinforcement learning because it involves rewards and penalties.

        LLM:
        For System A, I would use supervised learning, specifically Logistic Regression, because we have historical
        labeled data and are solving a binary classification problem.

        For System B, I would use unsupervised learning, specifically K-Means clustering, because there are no
        predefined labels, and the objective is to discover customer segments based on spending behavior.

        For System C, I would use reinforcement learning because the agent learns by interacting with its environment
        and receiving rewards or penalties, with the objective of maximizing cumulative rewards.
     */


    /*
    Spring Boot

    What is the difference between the following Spring annotations?

    @Component
    @Service
    @Repository

        Suppose you are developing a banking application containing these three classes:

        @Component
        public class EmailNotification {
        }


        @Service
        public class AccountService {
        }

        @Repository
        public class AccountDao {
        }

        Which annotation would you assign to each class and why?

        Are these three annotations interchangeable? What additional functionality does @Repository provide?

        these three are spring boots stereo type annotations. @component is used to let the springboot know to
        treat the annoted class as a componenet of the application
        @service - defines the complexity of the bussiness layer

        @repository - it is used in intercepting rae database -specific errors and converting into Spring's unified,
        unchecked DataAccessException hierarchy

        technically for bean registeration, the are interchangable- because @service and @Repository are both specialization
        of @Componenet

        LLM:
        @Component, @Service and @Repository are Spring stereotype annotations that allow classes to be discovered
        through component scanning and registered as Spring-managed beans.
        - @Component: A general-purpose annotation for Spring-managed components.
        - @Service: A specialization of @Component used for classes containing business logic.
        - @Repository: A specialization of @Component used for the persistence layer. It also enables translation
          of supported persistence-specific exceptions into Spring's unified, unchecked DataAccessException hierarchy
          when exception translation is configured.


     */
}
