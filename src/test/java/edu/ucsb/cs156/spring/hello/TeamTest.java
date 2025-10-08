package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void test_equals() {
        Team t1 = new Team();
        t1.setName("Pluh");
        t1.addMember("Catch");
        Team t2 = new Team();
        t2.setName("Chih");
        t2.addMember("Cuh");
        assert(!t1.equals(t2)); // F F
        assert(!t1.equals(6)); 
        assert(t1.equals(t1));
        Team t3 = new Team();
        t3.setName("Pluh");
        t3.addMember("Catch");
        assert(t1.equals(t3)); // T T
        Team t4 = new Team();
        t4.setName("Pluh");
        t4.addMember("Cuhdie");
        assert(!t1.equals(t4)); // T F
        Team t5 = new Team();
        t5.setName("Bru");
        t5.addMember("Catch");
        assert(!t1.equals(t5)); // F T
    }

    @Test
    public void test_hash_code() {
        Team t1 = new Team();
        t1.setName("foo");
        t1.addMember("bar");
        Team t2 = new Team();
        t2.setName("foo");
        t2.addMember("bar");
        assertEquals(t1.hashCode(), t2.hashCode());
        Team t3 = new Team();
        t3.setName("foo");
        t3.addMember("baz");
        assert(t1.hashCode() != t3.hashCode());
        Team t4 = new Team(); 
        assertEquals(1, t4.hashCode());
    }

    @Test
    public void test_hash_code_equivalent_mutation() {
        Team t = new Team();
        int result = t.hashCode();
        int expectedResult = 1;
        assertEquals(expectedResult, result);
    }

}
