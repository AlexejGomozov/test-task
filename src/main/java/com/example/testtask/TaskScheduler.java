package com.example.testtask;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component("taskQueueScheduler") // чтобы не конфликтовать с встроенным bean 'taskScheduler'
public class TaskScheduler {  

    private final TaskProcessor processor;

    public TaskScheduler(TaskProcessor processor) {
        this.processor = processor;
    }

    @Scheduled(fixedDelay = 2000)  // Каждые 2 секунды берём пачку задач NEW и пытаемся обработать (DONE/ERROR)
    public void tick() {
        processor.processBatch();
    }
}