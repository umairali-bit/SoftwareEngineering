package day1;

public class Questions
{
    /*

   1-  Umair, I see that you worked as a software engineer at Freddie Mac for almost three years.

    Can you walk me through the mortgage loan processing application you worked on, explain its business purpose,
    the technologies you used, and your individual responsibilities?


    The application I used to work on evaluated the loan eligibility through batch processing, We used
    autosys, and control -M to schedule and monitor the jobs.

    We retrieved loan - related information from thrid-party services using Spring webclient and applied businees
    rules to evaluate loan eligibility.

    My responsibilites included backend and front end development, thrid party API integration and troublshooting
    loan processing failures

    We also had an internal freddiemac application where we could inspect XML messages to understand why
    a particular loan failed.



    2- You mentioned that you used Spring WebClient to retrieve loan information from third-party services.

        Suppose your application is processing thousands of mortgage loans overnight, but one of the
        third-party APIs becomes slow and starts returning HTTP 503 errors.

        1. How would you handle this situation?
        2. How would you prevent the failing API from affecting the entire application?
        3. What resilience mechanisms would you use, and how do they work?

        If the application is slow I would apply timeouts so that our application does not wait
        indefinitelt for a response from the third-party api

        I would implement a retry mechanisim with a limited number of attempts and a delay between retreis
        to handle 503s

        I would also use a circuit breaker to temporarily stop sending request if the application continues to fail

        additionally I would use a rate limiter to control the number of requests sent to the third-party
        service.

    3 - You mentioned using a circuit breaker
         Can you explain its three states?
            1. CLOSED
            2. OPEN
            3. HALF_OPEN


            1. In the closed state, requests are sent normally
            2. when the failure rate reached the configured threshold, it transitions to the opne state and
                temporarily block the requests
            3. After a configured waiting period, it transitions to HALF_OPEN and allows a limited number of
                requests to check whether the service has recovered.

                if its recovered it return to close. otherwise it resturns to OPEN

    4- You mentioned that you used Spring WebClient at Freddie Mac to communicate with third-party services.
        1. What is the difference between WebClient and RestTemplate?
        2. What is the difference between blocking and non-blocking communication?
        3. Why might WebClient be more suitable for an application processing thousands of mortgage loans?
        4. Can WebClient also be used in a blocking manner?


        1. both resttemplate and webclietn are spring https clients that are used to communicate with external APIs
            The difference is in their waiting for a response

        2   RestTemplate sends one request and wait for the result which is called blocking
            Webclient doesn't wait, it sends multiple requests in progress concurrently which is called non blocking

        3, because of its non-blocking property

        4, yes by using.block()


     5 - Suppose a batch job at Freddie Mac is processing 5,000 mortgage loans. After processing 3,000
     loans, the batch job suddenly fails.

        How would you:
        1. Identify the cause of the failure?
        2. Determine which loans failed?
        3. Recover the remaining loans without processing the successful loans again?


        We used Autosys, and Control - M to schedule and monitor jobs. If a job failed I would first check the
        job status and application logs to identify the cause
        We also had an internal application where we could investigate individual loan fialures through XML messages
        Once the issue was resolved, we could follow the configured recovery process to restart the job.





     */
}
