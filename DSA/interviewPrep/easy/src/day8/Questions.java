package day8;

public class Questions {

    //ALL of these questions were asked in Day 7 

    /*

- What is the difference between checked and unchecked exceptions? Provide two examples of each.
- How would you create a custom InsufficientFundsException?
- Would you make it checked or unchecked? Why?
- What is the difference between throw and throws?


checked and unchecked exceptions are both inherit from Exception. Both could be caught using try and catch
block. checked exceptions forces compilers to handle the exception via try and catch block or declare using
throws keyword. for example IOException and SQL Exceptions

Unchecked exception donot have this compiler requirment. They typically extend the runtime exceptions. for example
Arithematic exception or NullPointer exception

for InsuffientFundsExceptions, I would extend runtime exceptions because it shows a business rule voilation that
can be handled centrally in the application.

Throw keyword explicitly throws an exception while throws propagates an exception to its caller.



     */


    /*

A bank trains a machine learning model to detect fraudulent transactions.

The testing dataset contains 10,000 transactions:
- 9,900 legitimate transactions.
- 100 fraudulent transactions.
The model predicts that every transaction is legitimate and achieves 99% accuracy.

Answer the following:
1. Is this a good fraud detection model? Why?
2. What is the difference between precision and recall?
3. What is the recall for the fraudulent class in this scenario?
4. Why can accuracy be misleading when working with imbalanced datasets?


No this is not a good fraud detection model because its missing 100 fraudulant transactions
recall is how many positve transactions are identified by the model correctly. precison is how many transactions
were actually positive that were marked positive by the model.

in this model, 0% percent were recalls

accuracy is misleading because a model is simply predicting the majority class
     */


    /*
    @Service
public class TransferService {

    @Transactional
    public void transfer(Long senderId,
                         Long receiverId,
                         double amount) {

        debitAccount(senderId, amount);
        creditAccount(receiverId, amount);
    }
}

1. What is the purpose of @Transactional?
2. If debitAccount() succeeds but creditAccount() throws a RuntimeException, what happens?
3. What could happen without @Transactional if both operations commit independently?
4. Does @Transactional roll back transactions for checked exceptions by default?

purpose of the @Transactional is to manage multipile database operations and maitain consistency.
if debitAccount() succeeds by creditAccount() throws a runtime exception, @Transactional will make a rollback to maintain
atomicity.

The database could have been inconsistent

by default springboot roll back transactions for unchecked exceptions but for checked exceptions we can make configurations
rollbackFor


     */
}
