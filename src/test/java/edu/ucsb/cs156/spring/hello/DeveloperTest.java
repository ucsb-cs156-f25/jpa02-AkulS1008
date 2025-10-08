package edu.ucsb.cs156.spring.hello;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Akul S.", Developer.getName());
        assertEquals("AkulS1008", Developer.getGithubId()); 
    }

    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)
        @Test
    public void getTeam_returns_team_with_correct_name() {
        Team  t = Developer.getTeam();
        assertEquals("f25-15", t.getName());
    }

    @Test
    public void getTeam_returns_team_with_correct_members() {
        Team  t = Developer.getTeam();
        assertTrue(t.getMembers().contains("Akul S."),"Team should contain Akul");
        assertTrue(t.getMembers().contains("Jayden L."),"Team should contain Jayden");
        assertTrue(t.getMembers().contains("Tim N."),"Team should contain Tim");
        assertTrue(t.getMembers().contains("Kelvin F."),"Team should contain Kelvin");
        assertTrue(t.getMembers().contains("Andrew X."),"Team should contain Andrew");
        assertTrue(t.getMembers().contains("Guntash G."),"Team should contain Guntash");
    }


}
