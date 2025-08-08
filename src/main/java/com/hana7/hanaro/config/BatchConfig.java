//package com.hana7.hanaro.config;
//
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class BatchConfig {
//    @Bean
//    public Job csvJob(JobRepository jobRepository, Step step) {
//        return new JobBuilder("csvJob", jobRepository)
//                .incrementer(new RunIdIncrementer())
//                .start(step)
//                .build();
//    }
//
//    @Bean
//    public Step step(JobRepository jobRepository,
//                     PlatformTransactionManager transactionManager, MemoRepository memoRepository) {
//        return new StepBuilder("csvStep", jobRepository)
//                .<Memo, Memo>chunk(5, transactionManager)
//                .reader(memoReader()) // StepScope로 CSV 경로 받음
//                .writer(memoWriter(memoRepository))
//                .build();
//    }
//
//    @Bean @StepScope
//    // memoReader(@Value("#{jobParameters['filePath']}") String filePath) {
//    protected FlatFileItemReader<Memo> memoReader() {
//        return new FlatFileItemReaderBuilder<Memo>()
//                .name("memoReader")
//                .resource(new ClassPathResource("memos.csv"))
//                .linesToSkip(1)
//                .delimited()
//                .names("memoText", "state")
//                .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
//                    setTargetType(Memo.class);
//                }}).build();
//    }
//
//    @Bean
//    public RepositoryItemWriter<Memo> memoWriter(CrudRepository<Memo, Integer> repository) {
//        return new RepositoryItemWriterBuilder<Memo>()
//                .repository(repository)
//                .methodName("save")
//                .build();
//    }
//
//
//}
