## Week 1 - Initial Setup

Date:2026-12-09

- Created the Spring Boot project and private GitHub repository.
- Encountered Git installation and authentication issues.
- Resolved the issues and pushed the initial commit.

## Week 2 - Membership Hierarchy

Date: 2026-12-20

- Implemented membership inheritance, constructors, getters
  and setters, and method overriding.
- Fixed errors in Jackson annotations and the no-argument
  constructor.
- Used an abstract membershipBenefits() method to demonstrate
  polymorphism.
- Created three JUnit tests and successfully passed all four
  project tests.

## Week 3 - Member Model

Date: 2026-12-22

- Created the Member class with private fields and constructors.
- Established a HAS-A relationship with Membership.
- Implemented getters and setters.
- Added a JUnit test for member details.
- Successfully passed all five project tests.

### Trainer Model - 2026-12-23

- Implemented the Trainer class with private fields,
  constructors, getters and setters.
- Created a JUnit test independently.
- Corrected the expected email and assertion syntax.
- Successfully passed all six project tests.

### FitnessClass Model - 2026-12-23

- Implemented FitnessClass with private fields,
  constructors, getters and setters.
- Used LocalDateTime to store the scheduled class time.
- Established a HAS-A relationship with Trainer.
- Created a unit test and verified seven passing tests.

### ClassBooking Model - 2026-12-23

- Implemented ClassBooking with Member and FitnessClass
  relationships.
- Introduced BookingStatus enum to represent booking states.
- Added a penalty field to support the no-show rule.
- Created a unit test and verified eight passing tests.

### Generic Repository Interface - 2026-12-24

- Created the generic CrudStore interface.
- Defined reusable CRUD method signatures.
- Used Optional to represent potentially missing entities.
- Used generic types to avoid duplicate repository contracts.

### Member Repository - 2026-12-24

- Implemented MemberRepository using the generic CrudStore interface.
- Used HashMap for in-memory CRUD operations.
- Used Optional to handle missing members.
- Added a save and retrieval test and verified nine passing tests.

### Member Repository Testing - 2026-12-25

- Added tests for missing members, listing, updating and deleting.
- Improved understanding of Optional and HashMap operations.
- Corrected assertion and variable declaration errors.
- Successfully passed all 13 project tests.

### Trainer Repository - 2026-12-25

- Created TrainerRepository using the generic CrudStore interface.
- Implemented in-memory CRUD operations using HashMap.
- Added five unit tests covering repository operations.
- Corrected the delete test to save the trainer before deletion.
- Successfully passed all 18 project tests.

### FitnessClass Repository - 2026-12-25

- Created FitnessClassRepository using CrudStore.
- Implemented HashMap-based CRUD operations.
- Added five repository tests.
- Verified capacity updates and class deletion.
- Successfully passed all 23 project tests.

### ClassBooking Repository - 2026-12-25

- Implemented ClassBookingRepository using CrudStore.
- Completed in-memory CRUD operations using HashMap.
- Added five repository tests, including booking status updates.
- Successfully passed all 28 project tests.

### Member Sample Data - 2026-12-26

- Created DataInitializer using CommandLineRunner.
- Used constructor injection to access MemberRepository.
- Added five sample members with different membership types.
- Verified startup data and all 28 passing tests.

### Trainer Data Initialization - 2026-12-26
- Added TrainerRepository through constructor dependency injection.
- Created five sample trainer objects.
- Implemented automatic trainer data loading at application startup.

### Fitness Class Data Initialization - 2026-12-29
- Injected FitnessClassRepository using constructor injection.
- Created five sample fitness classes.
- Assigned trainers to fitness classes.
- Used LocalDateTime to generate future class schedules.
- Implemented automatic fitness class data loading.

### Class Booking Data Initialization - 2026-12-29
- Injected ClassBookingRepository using constructor injection.
- Created five sample class bookings.
- Assigned existing members and fitness classes to bookings.
- Added BOOKED and CANCELLED booking statuses.
- Assigned multiple bookings to one member.
- Successfully passed all 28 existing unit tests.

### Custom Exception Classes - 2026-12-29
- Created ResourceNotFoundException for missing resources.
- Created BadRequestException for invalid input.
- Created ConflictException for business rule conflicts.
- Extended RuntimeException to implement unchecked exceptions.
- Used super(message) to pass error messages to the parent class.

### Global Exception Handling - 2026-12-29
- Created ErrorResponse to provide structured error messages.
- Implemented GlobalExceptionHandler using @RestControllerAdvice.
- Mapped custom exceptions to HTTP 400, 404 and 409 status codes.
- Used ResponseEntity to return error messages and HTTP statuses.

### Member Service Implementation - 2026-12-30
- Implemented CRUD operations in MemberService.
- Added member input validation and duplicate ID prevention.
- Reused validation logic through a private helper method.
- Preserved member IDs during updates.
- Prevented deletion of members with existing bookings.
- Implemented nine service unit tests using Mockito.
- All 37 tests passed successfully.

### Trainer Service Implementation - 2027-01-01
- Implemented trainer CRUD operations.
- Added input validation and duplicate ID prevention.
- Implemented trainer update with unchanged ID.
- Prevented deletion of trainers assigned to fitness classes.
- Successfully passed all 37 existing tests.

### Trainer Service Testing - 2027-01-01
- Implemented three Mockito unit tests for TrainerService.
- Verified missing trainer exception handling.
- Verified invalid specialization validation.
- Verified prevention of deletion of assigned trainers.
- Successfully passed all 40 tests.

### Fitness Class Service Implementation - 2027-01-01
- Implemented fitness class CRUD operations.
- Added input validation and duplicate ID prevention.
- Verified assigned trainers through TrainerRepository.
- Prevented capacity reduction below existing active bookings.
- Prevented deletion of fitness classes with existing bookings.
- Successfully passed all 40 existing tests.

### Fitness Class Service Testing and Code Documentation - 2027-01-01
- Added four Mockito tests for fitness class service validation.
- Tested trainer existence, invalid capacity and booking constraints.
- Added explanatory comments to improve code readability and understanding.

### Booking Operations and Variant C Implementation - 2027-01-02
- Implemented booking capacity and duplicate booking validation.
- Added cancellation, attendance and member booking history operations.
- Implemented switchable no-show penalty rules using interfaces and configuration.
- Updated sample data to support no-show demonstrations.
- Added six booking service tests and verified all 50 tests passed.