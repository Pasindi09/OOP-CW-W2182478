package com.coursework.gymfitness.config;

import com.coursework.gymfitness.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.coursework.gymfitness.model.Member;
import com.coursework.gymfitness.model.BasicMembership;
import com.coursework.gymfitness.model.PremiumMembership;
import com.coursework.gymfitness.model.StudentMembership;
import com.coursework.gymfitness.model.Trainer;
import com.coursework.gymfitness.repository.TrainerRepository;
import com.coursework.gymfitness.model.FitnessClass;
import com.coursework.gymfitness.repository.FitnessClassRepository;
import java.time.LocalDateTime;
import com.coursework.gymfitness.model.ClassBooking;
import com.coursework.gymfitness.model.BookingStatus;
import com.coursework.gymfitness.repository.ClassBookingRepository;

// Loads sample data into the in-memory repositories when the application starts.
@Component
public class DataInitializer implements CommandLineRunner {

    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;
    private final FitnessClassRepository fitnessClassRepository;
    private final ClassBookingRepository classBookingRepository;



    public DataInitializer(MemberRepository memberRepository,TrainerRepository trainerRepository,FitnessClassRepository fitnessClassRepository,ClassBookingRepository classBookingRepository ) {
        this.memberRepository = memberRepository;
        this.trainerRepository = trainerRepository;
        this.fitnessClassRepository= fitnessClassRepository;
        this.classBookingRepository = classBookingRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Member member1 = new Member(1L,"Alex","alex@example.com",new BasicMembership("Basic",3000));
        Member member2 = new Member(2L,"Sarah","sarah@example.com",new PremiumMembership("Premium",5000));
        Member member3 = new Member(3L,"Daniel","daniel@example.com",new StudentMembership("Student",2000));
        Member member4 = new Member(4L,"Emma","emma@example.com",new BasicMembership("Basic",3000));
        Member member5 = new Member(5L,"James","james@example.com",new PremiumMembership("Premium",5000));

        Trainer trainer1 = new Trainer(1L,"David","david@example.com","Yoga");
        Trainer trainer2 = new Trainer(2L,"Sarah","sarah@example.com","Boxing");
        Trainer trainer3 = new Trainer(3L,"Michael","michael@example.com","Strength Training");
        Trainer trainer4 = new Trainer(4L,"Olivia","olivia@example.com","Pilates");
        Trainer trainer5 = new Trainer(5L,"Ryan","ryan@example.com","Cardio");

        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1);
        FitnessClass fitnessClass1 = new FitnessClass(1L,"Yoga",20,tomorrow,trainer1);

        LocalDateTime in2days = LocalDateTime.now().plusDays(2);
        FitnessClass fitnessClass2 = new FitnessClass(2L,"Boxing",15,in2days,trainer2);

        LocalDateTime in3days = LocalDateTime.now().plusDays(3);
        FitnessClass fitnessClass3 = new FitnessClass(3L,"Strength Training",25,in3days,trainer3);

        LocalDateTime in4days = LocalDateTime.now().plusDays(4);
        FitnessClass fitnessClass4 = new FitnessClass(4L,"Pilates",10,in4days,trainer4);

        LocalDateTime in5days = LocalDateTime.now().plusDays(5);
        FitnessClass fitnessClass5 = new FitnessClass(5L,"Cardio",30,in5days,trainer5);

        LocalDateTime bookingTime = LocalDateTime.now();
        ClassBooking classBooking1 = new ClassBooking(1L, member1, fitnessClass1,bookingTime,0.0,BookingStatus.BOOKED );
        ClassBooking classBooking2 = new ClassBooking(2L, member2, fitnessClass2,bookingTime,0.0,BookingStatus.BOOKED );
        ClassBooking classBooking3 = new ClassBooking(3L, member3, fitnessClass3,bookingTime,0.0,BookingStatus.BOOKED );
        ClassBooking classBooking4 = new ClassBooking(4L, member4, fitnessClass4,bookingTime,0.0,BookingStatus.CANCELLED );
        ClassBooking classBooking5 = new ClassBooking(5L, member1, fitnessClass5,bookingTime,0.0,BookingStatus.BOOKED );

        memberRepository.save(member1);
        memberRepository.save(member2);
        memberRepository.save(member3);
        memberRepository.save(member4);
        memberRepository.save(member5);

        trainerRepository.save(trainer1);
        trainerRepository.save(trainer2);
        trainerRepository.save(trainer3);
        trainerRepository.save(trainer4);
        trainerRepository.save(trainer5);

        fitnessClassRepository.save(fitnessClass1);
        fitnessClassRepository.save(fitnessClass2);
        fitnessClassRepository.save(fitnessClass3);
        fitnessClassRepository.save(fitnessClass4);
        fitnessClassRepository.save(fitnessClass5);

        classBookingRepository.save(classBooking1);
        classBookingRepository.save(classBooking2);
        classBookingRepository.save(classBooking3);
        classBookingRepository.save(classBooking4);
        classBookingRepository.save(classBooking5);

        System.out.println("Members loaded: " + memberRepository.findAll().size());
        System.out.println("Trainers loaded: " + trainerRepository.findAll().size());
        System.out.println("FitnessClasses loaded: " +  fitnessClassRepository.findAll().size());
        System.out.println("ClassBookings loaded: " + classBookingRepository.findAll().size());

    }


}
