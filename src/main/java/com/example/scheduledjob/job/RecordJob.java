package com.example.scheduledjob.job;
import com.example.scheduledjob.service.RecordService;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

    @Component
    public class
    RecordJob extends QuartzJobBean {

        private final RecordService recordService;

        public RecordJob(RecordService recordService) {
            this.recordService = recordService;
        }

        @Override
        protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
            recordService.fetch();
        }
    }

