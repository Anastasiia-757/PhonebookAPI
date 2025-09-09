package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.ContactDto;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.phonebook.data.ObjectsData.auth;
import static com.phonebook.data.ObjectsData.contactDto;
import static com.phonebook.endpoints.AuthApi.login;
import static com.phonebook.endpoints.ContactApi.addContact;
import static com.phonebook.endpoints.ContactApi.updateContact;
import static org.hamcrest.Matchers.equalTo;

public class ModifyContactTest extends TestBase {

    String token;
    String id;

    @BeforeMethod
    public void preRequest() {
        String responseToken = login(auth).statusCode(200)
                .extract().path("token");
        System.out.println("TOKEN: " + responseToken);
        token = responseToken;

        String message = addContact(AUTH, token, contactDto)
                .assertThat().statusCode(200)
                .extract().path("message");

        String[] split = message.split(": ");
        id = split[1];
        System.out.println("CONTACT ID: " + id);
    }

    @Test
    public void updateContactSuccessTest() {
        ContactDto updatedContact = ContactDto.builder()
                .id(id)
                .name("Oliv")
                .lastName("Kane")
                .email("kan1@gm.com")
                .phone("1234567890")
                .address("Berlin")
                .description("goalkeeper")
                .build();

        // String message =
        updateContact(AUTH, token, id, updatedContact)
                .assertThat().statusCode(200)
                .assertThat().body("message", equalTo("Contact was updated"));
        //        .extract().path("message");
        //  System.out.println(message);
    }
}