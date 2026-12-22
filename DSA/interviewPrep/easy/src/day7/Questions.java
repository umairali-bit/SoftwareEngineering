package day7;

public class Questions {

    /*

    What is the difference between checked and unchecked exceptions in Java?

    Suppose you are developing a banking application and want to create a custom exception called
    InsufficientFundsException.
    - What is the difference between checked and unchecked exceptions?
    - Give one example of each.
    - Would you extend Exception or RuntimeException when creating InsufficientFundsException? Why?
    - What is the difference between throw and throws?


    The checked exceptions are pointed out by compilers, while unchecked exceptions are manually implemented through
    try and catch blocks.

    To create a custom exception I would write a Global exception hnadler class annotated by @ResrControllerAdvice.
    I would also create a record named ApiErrorResponse that would contain all the required fields for the respective
    exceptions, like timestamp, status, error, message and path.

    This custom exception would be unchecked exception because compiler is not forcing its implementation.
    examples of unchecked exceptions are IOExceptiuon, SQL Exception , while unchecked exceptions are NullPointer exceptions
    and arithmatic exceptions. Both of Unchecked and checked exceptions are inherited from Exceptions.

    for insufficinetFundsExceptions I would extend runtime exception to point down the unchecked exception.

    throws is used for checked exception where Java checks issues at compile time,
    Throw is used for unchked exception where Java checks issues at runtime


    LLM:

    Checked exceptions are exceptions that the compiler requires us to either handle using try-catch or declare using
    the throws keyword. Examples include IOException and SQLException.

    Unchecked exceptions do not have this compiler requirement and typically extend RuntimeException.
    Examples include NullPointerException and ArithmeticException.

    For InsufficientFundsException, I would extend RuntimeException because it represents a business rule
    violation that can be handled centrally in the application.

    The throw keyword explicitly throws an exception, whereas the throws keyword declares exceptions that a method
    may propagate to its caller.

     */


    /*
    AI:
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


        No, this is not a good fraud detection model despite having 99% accuracy because it fails to detect any
        fraudulent transactions.

        Precision measures how many predicted positive cases are actually positive, whereas recall
        measures how many actual positive cases are correctly identified.

        In this scenario, recall is 0% because the model detects none of the 100 fraudulent transactions.

        Accuracy can be misleading in imbalanced datasets because a model can achieve high accuracy by
        simply predicting the majority class.
     */


    /*
    SpringBoot
    Consider the following banking service:

    @Service
        public class TransferService {

            @Transactional
            public void transfer(Long senderId,
                                 Long receiverId,
                                 double amount) {

                debitAccount(senderId, amount);
                creditAccount(receiverId, amount);
    }

    Assume both operations modify the same database.
1. What is the purpose of @Transactional?
2. If debitAccount() succeeds but creditAccount() throws a RuntimeException, what happens?
3. What could happen without @Transactional if both operations commit independently?
4. Does @Transactional roll back transactions for checked exceptions by default?


LLM:

The purpose of @Transactional is to manage multiple database operations as a single transaction and maintain data
consistency.

If the debit operation succeeds but the credit operation throws an unhandled RuntimeException, Spring rolls back the
transaction, undoing the debit.

Without a shared transaction, independently committed operations could leave the database in an inconsistent state.

By default, Spring rolls back for unchecked exceptions and errors, but not checked exceptions. We can configure
rollbackFor to include checked exceptions.
}

     */
}
