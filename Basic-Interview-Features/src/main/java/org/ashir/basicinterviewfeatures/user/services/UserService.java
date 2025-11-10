package org.ashir.basicinterviewfeatures.user.services;


import org.ashir.basicinterviewfeatures.exceptions.BaseException;
import org.ashir.basicinterviewfeatures.user.dao.User;
import org.ashir.basicinterviewfeatures.user.dto.UserCreateDto;
import org.ashir.basicinterviewfeatures.user.dto.UsersRespDto;
import org.ashir.basicinterviewfeatures.user.repositories.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public Page<UsersRespDto> getAllUsers(String name, int pageNo, int size) {

        Sort sort = Sort.by("name").descending();
        Pageable pageable = PageRequest.of(pageNo,size,sort);

        Page<User> users;

        users = userRepository.findAllByNameContaining(name,pageable);

        if(!users.hasContent()) {
            throw new BaseException(404,"Users not found", "40401");
        }

        return users.map(UsersRespDto::new);

    }

    public List<UsersRespDto> createBulkUsers(List<UserCreateDto> userDtos) {
        List<User> users = userDtos.stream()
                .map(this::mapToEntity)
                .collect(Collectors.toList());

        List<User> savedUsers = userRepository.saveAll(users);

        return savedUsers.stream()
                .map(UsersRespDto::new)
                .collect(Collectors.toList());
    }

    private User mapToEntity(UserCreateDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setUserName(dto.getUserName());
        user.setPhone(dto.getPhone());
        return user;
    }

    public void testStream() {
        // Sample data for demonstration
        List<User> users = Arrays.asList(
            createSampleUser(1L, "John Doe", "johndoe", 1234567890L),
            createSampleUser(2L, "Jane Smith", "janesmith", 9876543210L),
            createSampleUser(3L, "Bob Johnson", "bobjohnson", 5555555555L),
            createSampleUser(4L, "Alice Brown", "alicebrown", 1111111111L),
            createSampleUser(5L, "Charlie Davis", "charliedavis", 2222222222L),
            createSampleUser(6L, "John Miller", "johnmiller", 3333333333L)
        );

        System.out.println("=== Stream API Examples ===\n");

        // 1. FILTER - Filter users whose name contains "John"
        System.out.println("1. FILTER - Users with 'John' in name:");
        users.stream()
            .filter(user -> user.getName().contains("John"))
            .forEach(user -> System.out.println("  " + user.getName()));

        // 2. MAP - Transform users to their usernames
        System.out.println("\n2. MAP - All usernames:");
        List<String> usernames = users.stream()
            .map(User::getUserName)
            .toList();
        usernames.forEach(username -> System.out.println("  " + username));

        // 3. FILTER + MAP - Get phone numbers of users whose name starts with 'A'
        System.out.println("\n3. FILTER + MAP - Phone numbers of users starting with 'A':");
        users.stream()
            .filter(user -> user.getName().startsWith("A"))
            .map(User::getPhone)
            .forEach(phone -> System.out.println("  " + phone));

        // 4. DISTINCT - Get unique first names
        System.out.println("\n4. DISTINCT - Unique first names:");
        users.stream()
            .map(user -> user.getName().split(" ")[0])
            .distinct()
            .forEach(firstName -> System.out.println("  " + firstName));

        // 5. SORTED - Sort users by name
        System.out.println("\n5. SORTED - Users sorted by name:");
        users.stream()
            .sorted(Comparator.comparing(User::getName))
            .forEach(user -> System.out.println("  " + user.getName()));

        // 6. LIMIT - Get first 3 users
        System.out.println("\n6. LIMIT - First 3 users:");
        users.stream()
            .limit(3)
            .forEach(user -> System.out.println("  " + user.getName()));

        // 7. SKIP - Skip first 2 users and get the rest
        System.out.println("\n7. SKIP - Users after skipping first 2:");
        users.stream()
            .skip(2)
            .forEach(user -> System.out.println("  " + user.getName()));

        // 8. REDUCE - Sum all phone numbers (as demonstration)
        System.out.println("\n8. REDUCE - Sum of all phone numbers:");
        Optional<Long> totalPhoneSum = users.stream()
            .map(User::getPhone)
            .reduce(Long::sum);
        totalPhoneSum.ifPresent(sum -> System.out.println("  Total: " + sum));

        // 9. COLLECT - Group users by first letter of name
        System.out.println("\n9. COLLECT (groupingBy) - Users grouped by first letter:");
        Map<Character, List<User>> groupedUsers = users.stream()
            .collect(Collectors.groupingBy(user -> user.getName().charAt(0)));
        groupedUsers.forEach((letter, userList) -> {
            System.out.println("  " + letter + ": " + userList.stream()
                .map(User::getName)
                .collect(Collectors.joining(", ")));
        });

        // 10. COLLECT - Count users by first letter
        System.out.println("\n10. COLLECT (counting) - Count users by first letter:");
        Map<Character, Long> userCounts = users.stream()
            .collect(Collectors.groupingBy(
                user -> user.getName().charAt(0),
                Collectors.counting()
            ));
        userCounts.forEach((letter, count) ->
            System.out.println("  " + letter + ": " + count + " users"));

        // 11. FLATMAP - Get all words from all user names
        System.out.println("\n11. FLATMAP - All words from user names:");
        users.stream()
            .map(User::getName)
            .flatMap(name -> Arrays.stream(name.split(" ")))
            .distinct()
            .sorted()
            .forEach(word -> System.out.println("  " + word));

        // 12. ANYMATCH / ALLMATCH / NONEMATCH
        System.out.println("\n12. MATCH operations:");
        boolean hasJohn = users.stream()
            .anyMatch(user -> user.getName().contains("John"));
        System.out.println("  Any user contains 'John': " + hasJohn);

        boolean allHavePhone = users.stream()
            .allMatch(user -> user.getPhone() != null);
        System.out.println("  All users have phone: " + allHavePhone);

        boolean noneHaveEmptyName = users.stream()
            .noneMatch(user -> user.getName().isEmpty());
        System.out.println("  No user has empty name: " + noneHaveEmptyName);

        // 13. FINDFIRST / FINDANY
        System.out.println("\n13. FIND operations:");
        Optional<User> firstUserWithA = users.stream()
            .filter(user -> user.getName().startsWith("A"))
            .findFirst();
        firstUserWithA.ifPresent(user ->
            System.out.println("  First user starting with 'A': " + user.getName()));

        // 14. PARALLEL STREAM - Process users in parallel
        System.out.println("\n14. PARALLEL STREAM - Processing usernames:");
        users.parallelStream()
            .map(User::getUserName)
            .map(String::toUpperCase)
            .sorted()
            .forEach(username -> System.out.println("  " + username));

        // 15. COMPLEX EXAMPLE - Chain multiple operations
        System.out.println("\n15. COMPLEX EXAMPLE - Users with phone ending in specific digits, sorted by name:");
        Map<String, List<String>> complexResult = users.stream()
            .filter(user -> user.getPhone().toString().endsWith("0"))
            .sorted(Comparator.comparing(User::getName))
            .collect(Collectors.groupingBy(
                user -> user.getName().split(" ")[0], // Group by first name
                Collectors.mapping(User::getUserName, Collectors.toList())
            ));
        complexResult.forEach((firstName, usernameList) ->
            System.out.println("  " + firstName + ": " + String.join(", ", usernameList)));

        // 16. CUSTOM COLLECTOR - Join all names with custom formatting
        System.out.println("\n16. CUSTOM COLLECTOR - All names joined:");
        String allNames = users.stream()
            .map(User::getName)
            .collect(Collectors.joining(" | ", "[", "]"));
        System.out.println("  " + allNames);

        System.out.println("\n=== End of Stream Examples ===");
    }

    private User createSampleUser(Long id, String name, String userName, Long phone) {
        User user = new User();
        user.setId(id);
        user.setName(name);
        user.setUserName(userName);
        user.setPhone(phone);
        return user;
    }
}
