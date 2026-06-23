package cmmg.test_spring_batch.listeners;

import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class JobExecutionHandlerListener implements JobExecutionListener {
    
    @Override
    public void afterJob(JobExecution jobExecution) {
        if (jobExecution.getStatus().isUnsuccessful()) {
            System.out.println("Job failed with the following exceptions: " + jobExecution.getAllFailureExceptions());
        }
    }
}
