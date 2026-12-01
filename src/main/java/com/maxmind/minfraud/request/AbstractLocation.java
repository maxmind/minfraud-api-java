package com.maxmind.minfraud.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.maxmind.minfraud.AbstractModel;
import java.time.ZonedDateTime;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * This class represents the shared location behavior between Billing and Shipping.
 */
public abstract sealed class AbstractLocation extends AbstractModel
    permits Billing, Shipping {
    private final String firstName;
    private final String lastName;
    private final String company;
    private final String address;
    private final String address2;
    private final String city;
    private final String region;
    private final String country;
    private final String postal;
    private final String phoneNumber;
    private final String phoneCountryCode;
    private final PhoneVerificationMethod phoneVerificationMethod;
    private final Boolean phoneWasVerificationSuccessful;
    private final ZonedDateTime phoneVerificationTime;

    protected AbstractLocation(AbstractLocation.Builder builder) {
        firstName = builder.firstName;
        lastName = builder.lastName;
        company = builder.company;
        address = builder.address;
        address2 = builder.address2;
        city = builder.city;
        region = builder.region;
        country = builder.country;
        postal = builder.postal;
        phoneNumber = builder.phoneNumber;
        phoneCountryCode = builder.phoneCountryCode;
        phoneVerificationMethod = builder.phoneVerificationMethod;
        phoneWasVerificationSuccessful = builder.phoneWasVerificationSuccessful;
        phoneVerificationTime = builder.phoneVerificationTime;
    }

    /**
     * {@code Builder} creates instances of the parent class from values set by the builder's
     * methods.
     *
     * @param <T> the builder class
     */
    @SuppressWarnings("unchecked")
    abstract static class Builder<T extends AbstractLocation.Builder<T>> {
        private static final Pattern COUNTRY_CODE_PATTERN = Pattern.compile("^[A-Z]{2}$");

        String firstName;
        String lastName;
        String company;
        String address;
        String address2;
        String city;
        String region;
        String country;
        String postal;
        String phoneNumber;
        String phoneCountryCode;
        PhoneVerificationMethod phoneVerificationMethod;
        Boolean phoneWasVerificationSuccessful;
        ZonedDateTime phoneVerificationTime;

        /**
         * @param name The first name associated with the address
         * @return The builder object.
         */
        public final T firstName(String name) {
            firstName = name;
            return (T) this;
        }

        /**
         * @param name The last name associated with the address
         * @return The builder object.
         */
        public final T lastName(String name) {
            lastName = name;
            return (T) this;
        }

        /**
         * @param name The company name associated with the address
         * @return The builder object.
         */
        public final T company(String name) {
            company = name;
            return (T) this;
        }

        /**
         * @param address The first line of the address
         * @return The builder object.
         */
        public final T address(String address) {
            this.address = address;
            return (T) this;
        }

        /**
         * @param address2 The second line of the address
         * @return The builder object.
         */
        public final T address2(String address2) {
            this.address2 = address2;
            return (T) this;
        }

        /**
         * @param name The city associated with the address
         * @return The builder object.
         */
        public final T city(String name) {
            city = name;
            return (T) this;
        }

        /**
         * @param code The ISO 3166-2 subdivision code for the region associated with the address
         * @return The builder object.
         */
        public final T region(String code) {
            region = code;
            return (T) this;
        }

        /**
         * @param code The ISO 3166-1 alpha-2 country code for the country associated with the
         *             address (e.g, "US")
         * @return The builder object.
         * @throws IllegalArgumentException when code is not a two-letter country code.
         */
        public final T country(String code) {
            if (!COUNTRY_CODE_PATTERN.matcher(code).matches()) {
                throw new IllegalArgumentException(
                    "Expected two-letter country code in the ISO 3166-1 alpha-2 format");
            }
            country = code;
            return (T) this;
        }

        /**
         * @param code The postal code for associated with the address
         * @return The builder object.
         */
        public final T postal(String code) {
            postal = code;
            return (T) this;
        }

        /**
         * @param code The phone country code for the phone number associated with the address
         * @return The builder object.
         */
        public final T phoneCountryCode(String code) {
            phoneCountryCode = code;
            return (T) this;
        }

        /**
         * @param number The phone number, without the country code, associated with the address
         * @return The builder object.
         */
        public final T phoneNumber(String number) {
            phoneNumber = number;
            return (T) this;
        }

        /**
         * @param method The method used for the most recent completed verification of the phone
         *               number associated with the address. If the phone number is not verified,
         *               you can set the method of the most recent attempt if your system records
         *               it. Do not set this if you did not try to verify the phone number.
         * @return The builder object.
         */
        public final T phoneVerificationMethod(PhoneVerificationMethod method) {
            phoneVerificationMethod = method;
            return (T) this;
        }

        /**
         * @param wasSuccessful Whether the end user has verified that they control the phone
         *                      number associated with the address, as of the time of the event.
         *                      Set this to {@code true} if your system considers the phone
         *                      number verified as of the time of the event. An earlier completed
         *                      verification still counts, even if a newer attempt is pending or
         *                      failed. Set it to {@code false} if the phone number is not
         *                      verified. This includes one whose only verification is pending or
         *                      failed, and one that you did not try to verify. Leaving this
         *                      unset is not equivalent to {@code false}. If your system does not
         *                      track phone verification, leave this unset.
         * @return The builder object.
         */
        public final T phoneWasVerificationSuccessful(Boolean wasSuccessful) {
            phoneWasVerificationSuccessful = wasSuccessful;
            return (T) this;
        }

        /**
         * @param time The date and time that the end user completed the most recent
         *             verification of the phone number associated with the address, if
         *             known. Set this only if {@code phoneWasVerificationSuccessful} is
         *             {@code true}. The time must not be before 1970-01-01T00:00:00Z or
         *             more than two days in the future. The web service ignores a time
         *             outside this range and returns a warning.
         * @return The builder object.
         */
        public final T phoneVerificationTime(ZonedDateTime time) {
            phoneVerificationTime = time;
            return (T) this;
        }

        abstract AbstractLocation build();
    }

    /**
     * @return The first name associated with the address
     */
    @JsonProperty("first_name")
    public final String firstName() {
        return firstName;
    }

    /**
     * @return The last name associated with the address
     */
    @JsonProperty("last_name")
    public final String lastName() {
        return lastName;
    }

    /**
     * @return The company name associated with the address
     */
    @JsonProperty("company")
    public final String company() {
        return company;
    }


    /**
     * @return The first line of the address
     */
    @JsonProperty("address")
    public final String address() {
        return address;
    }


    /**
     * @return The second line of the address
     */
    @JsonProperty("address_2")
    public final String address2() {
        return address2;
    }


    /**
     * @return The city associated with the address
     */
    @JsonProperty("city")
    public final String city() {
        return city;
    }


    /**
     * @return The region code associated with the address
     */
    @JsonProperty("region")
    public final String region() {
        return region;
    }


    /**
     * @return The country associated with the address
     */
    @JsonProperty("country")
    public final String country() {
        return country;
    }

    /**
     * @return The postal code associated with the address
     */
    @JsonProperty("postal")
    public final String postal() {
        return postal;
    }

    /**
     * @return The phone number associated with the address
     */
    @JsonProperty("phone_number")
    public final String phoneNumber() {
        return phoneNumber;
    }

    /**
     * @return The phone number country code associated with the address
     */
    @JsonProperty("phone_country_code")
    public final String phoneCountryCode() {
        return phoneCountryCode;
    }

    /**
     * @return The method used for the most recent completed verification of the phone number
     *     associated with the address, or for the most recent attempt if it is not verified
     */
    @JsonProperty("phone_verification_method")
    public final PhoneVerificationMethod phoneVerificationMethod() {
        return phoneVerificationMethod;
    }

    /**
     * @return Whether the end user has verified that they control the phone number associated
     *     with the address, as of the time of the event
     */
    @JsonProperty("phone_was_verification_successful")
    public final Boolean phoneWasVerificationSuccessful() {
        return phoneWasVerificationSuccessful;
    }

    /**
     * @return The date and time that the end user completed the most recent verification of
     *     the phone number associated with the address
     */
    @JsonProperty("phone_verification_time")
    public final ZonedDateTime phoneVerificationTime() {
        return phoneVerificationTime;
    }

    /**
     * Enumerated phone verification methods.
     */
    public enum PhoneVerificationMethod {
        /**
         * A code delivered to the phone, such as by SMS, voice call, or messaging app
         */
        DELIVERED_CODE,
        /**
         * Verification through the mobile network operator, such as silent network
         * authentication
         */
        NETWORK,
        /**
         * Another verification method
         */
        OTHER;

        /**
         * @return a string representation of the object.
         */
        public String toString() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}
