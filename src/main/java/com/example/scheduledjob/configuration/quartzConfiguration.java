package com.example.scheduledjob.configuration;
import com.example.scheduledjob.job.RecordJob;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class quartzConfiguration {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public JobDetail recordJobDetail() {
        return JobBuilder.newJob(RecordJob.class)
                .withIdentity("mysqlRecordSyncJob")
                .storeDurably()
                .build();}

    @Bean
    public Trigger recordJobTrigger(JobDetail recordJobDetail) {
        CronScheduleBuilder scheduleBuilder = CronScheduleBuilder.cronSchedule("*/10 * * * * ?");
        return TriggerBuilder.newTrigger()
                .forJob(recordJobDetail)
                .withIdentity("mysqlRecordSyncTrigger")
                .withSchedule(scheduleBuilder)
                .build();
    }
}