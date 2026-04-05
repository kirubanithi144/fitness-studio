package com.corefitness;

import com.corefitness.model.Workout;
import com.corefitness.repository.WorkoutRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupDataLoader implements CommandLineRunner {

    private final WorkoutRepository workoutRepository;

    public StartupDataLoader(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    @Override
    public void run(String... args) {
        if (workoutRepository.count() == 0) {
            workoutRepository.save(new Workout("Cardio Blast", "High intensity running and jumping", 45));
            workoutRepository.save(new Workout("Strength Builder", "Weight training and muscle building", 60));
            workoutRepository.save(new Workout("Yoga Flow", "Flexibility and balance training", 40));
            System.out.println("✅ Sample workouts inserted into database");
        }
    }
}
