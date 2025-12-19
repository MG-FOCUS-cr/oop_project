# Testing Guide - Sports Club Management System

## Quick Start

### Running the Application
1. Double-click `run.bat` or execute in command prompt
2. The system will load saved data or initialize with test data
3. Navigate through the interactive menu

## Test Scenarios

### 1. Athlete Management

#### Test Case 1.1: Add New Athlete
```
Main Menu → 1 (Manage Athletes) → 1 (Add Athlete)
Input:
- ID: A003
- Last Name: Meziane
- First Name: Karim
- Age: 12
- Medical Report: true
Expected: "Athlete added successfully!"
```

#### Test Case 1.2: Register Athlete to Group
```
Main Menu → 1 → 2 (Register to Group)
Input:
- Athlete ID: A003
- Group ID: G001 (if age matches level)
Expected: Success or appropriate exception
```

#### Test Case 1.3: Pay Fees
```
Main Menu → 1 → 4 (Pay Fees)
Input:
- Athlete ID: A001
- Amount: 3000
Expected: Payment status updated
```

#### Test Case 1.4: Invalid Medical Report
```
Try registering athlete without valid medical report
Expected: InvalidMedicalReportException
```

### 2. Coach Management

#### Test Case 2.1: Add Coach
```
Main Menu → 2 (Manage Coaches) → 1 (Add Coach)
Input:
- ID: C003
- Last Name: Hamidi
- First Name: Rachid
- Age: 38
- Max Groups: 2
- Hourly Rate: 550
Expected: "Coach added successfully!"
```

#### Test Case 2.2: Assign Group to Coach
```
Main Menu → 2 → 2 (Assign Group)
Input:
- Coach ID: C003
- Group ID: G001
Expected: Group assigned, hours recalculated
```

#### Test Case 2.3: Calculate Salary
```
Main Menu → 2 → 4 (Calculate Salary)
Input:
- Coach ID: C001
Expected: Display monthly salary based on hours worked
```

#### Test Case 2.4: Coach Capacity Exceeded
```
Try assigning more groups than coach capacity
Expected: CoachCapacityExceededException
```

### 3. Discipline Management

#### Test Case 3.1: Add Discipline
```
Main Menu → 3 (Manage Disciplines) → 1 (Add Discipline)
Input:
- Name: Taekwondo
- Description: Korean martial art
- Max Groups: 4
- Monthly Fee: 2800
- Max Sessions: 10
- Min Age: 7
Expected: "Discipline added successfully!"
```

#### Test Case 3.2: Check Registration Status
```
Main Menu → 3 → 4 (Check Registration Status)
Input:
- Discipline: Karate
Expected: Display if registration can be opened
```

### 4. Group Management

#### Test Case 4.1: Create Group
```
Main Menu → 4 (Manage Groups) → 1 (Create Group)
Input:
- Group ID: G003
- Discipline: Karate
- Level: JUNIOR
- Capacity: 8
Expected: "Group created successfully!"
```

#### Test Case 4.2: Add Session
```
Main Menu → 4 → 2 (Add Session)
Input:
- Group ID: G003
- Place: Dojo C
- Day: Thursday
- Time: 17:00
- Duration: 2.0
Expected: Session added, coach hours updated
```

#### Test Case 4.3: Schedule Conflict
```
Try adding session with same day/time as existing session
Expected: ScheduleConflictException
```

#### Test Case 4.4: Modify Session
```
Main Menu → 4 → 4 (Modify Session)
Input:
- Group ID: G001
- Session Index: 0
- New Duration: 2.0
Expected: Session modified, coach hours recalculated
```

#### Test Case 4.5: Verify Athletes Level
```
Main Menu → 4 → 6 (Verify Athletes Level)
Input:
- Group ID: G001
Expected: Confirmation that all athletes match level
```

### 5. Tournament Management

#### Test Case 5.1: Create Tournament
```
Main Menu → 5 (Manage Tournaments) → 1 (Create Tournament)
Input:
- Name: Karate Championship 2024
- Date: 2024-06-15
- Discipline: Karate
- Level: CHILD
Expected: "Tournament created successfully!"
```

#### Test Case 5.2: Add Participant
```
Main Menu → 5 → 2 (Add Participant)
Input:
- Tournament Name: Karate Championship 2024
- Athlete ID: A001
Expected: Participant added (if eligible)
```

#### Test Case 5.3: Invalid Participant
```
Try adding athlete from different discipline/level
Expected: Exception with appropriate message
```

#### Test Case 5.4: Generate Results
```
Main Menu → 5 → 4 (Generate Results)
Input:
- Tournament Name: Karate Championship 2024
Expected: Random ranking generated and displayed
```

### 6. Search Functionality

#### Test Case 6.1: Search Athlete by ID
```
Main Menu → 6 (Search) → 1 (Search Athlete by ID)
Input:
- ID: A001
Expected: Display athlete details
```

#### Test Case 6.2: Search Athletes by Discipline
```
Main Menu → 6 → 2 (Search Athletes by Discipline)
Input:
- Discipline: Karate
Expected: List all athletes in Karate
```

#### Test Case 6.3: Search Available Coaches
```
Main Menu → 6 → 3 (Search Available Coaches)
Expected: List coaches who can still supervise groups
```

#### Test Case 6.4: Search Tournaments by Date
```
Main Menu → 6 → 4 (Search Tournaments by Date)
Input:
- Date: 2024-06-15
Expected: List all tournaments on that date
```

### 7. Statistics

#### Test Case 7.1: View Statistics
```
Main Menu → 7 (Statistics)
Expected: Display:
- Total Athletes
- Average Age
- Most Popular Discipline
- Monthly Profit
```

### 8. Data Persistence

#### Test Case 8.1: Save Data
```
Main Menu → 8 (Save Data)
Expected: "Data saved successfully to club_data.txt"
```

#### Test Case 8.2: Load Data
```
Exit and restart application
Expected: Previously saved data loaded automatically
```

## Exception Testing

### Test All Constraints:
1. **InvalidAgeException**: Register athlete below minimum age
2. **InvalidMedicalReportException**: Register without medical report
3. **DuplicateRegistrationException**: Register twice in same discipline
4. **GroupCapacityExceededException**: Add athlete to full group
5. **CoachCapacityExceededException**: Assign too many groups to coach
6. **ScheduleConflictException**: Create conflicting sessions
7. **InvalidLevelException**: Add athlete to wrong level group
8. **PaymentException**: Incomplete payment handling

## Edge Cases

1. **Empty Lists**: Search when no data exists
2. **Boundary Ages**: Test age limits (3, 9, 10, 15, 16, 18)
3. **Maximum Capacity**: Fill groups to capacity
4. **Zero Payment**: Pay 0 amount
5. **Negative Values**: Try negative ages, fees, etc.

## Performance Testing

1. Add 10 athletes rapidly
2. Create 5 groups in one discipline
3. Add multiple sessions to one group
4. Generate tournament with many participants

## Integration Testing

### Complete Workflow:
1. Add discipline
2. Create group in discipline
3. Add coach
4. Assign coach to group
5. Add sessions to group
6. Add athlete
7. Register athlete to group
8. Pay fees
9. Create tournament
10. Add athlete to tournament
11. Generate results
12. View statistics
13. Save data

## Expected Results Summary

All operations should:
- Validate input properly
- Throw appropriate exceptions for invalid operations
- Update related entities automatically (e.g., coach hours)
- Display clear success/error messages
- Maintain data consistency
- Save/load data correctly

## Known Limitations

1. Tournament search uses simple name matching
2. File persistence is basic (no encryption)
3. No undo functionality
4. Limited to command-line interface
5. No concurrent user support

## Troubleshooting

**Issue**: Compilation errors
**Solution**: Ensure all .java files are in correct packages

**Issue**: Data not saving
**Solution**: Check write permissions in project directory

**Issue**: Exception on startup
**Solution**: Delete club_data.txt and restart with fresh data

**Issue**: Invalid input crashes program
**Solution**: Enter data in correct format (numbers for numeric fields)