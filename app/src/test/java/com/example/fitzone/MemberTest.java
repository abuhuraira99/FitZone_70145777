package com.example.fitzone;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Checks the Member class from Task 4.
 */
public class MemberTest {

    @Test
    public void memberIdIsFzFollowedBySapId() {
        Member member = new Member("Ali Khan", "12345678", "ali@uol.edu.pk");
        assertEquals("FZ-12345678", member.getMemberId());
    }

    @Test
    public void gettersReturnConstructorValues() {
        Member member = new Member("Ali Khan", "12345678", "ali@uol.edu.pk");
        assertEquals("Ali Khan", member.getName());
        assertEquals("12345678", member.getSapId());
        assertEquals("ali@uol.edu.pk", member.getEmail());
    }
}
