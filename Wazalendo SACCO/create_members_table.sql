CREATE TABLE Members (
    MemberID TEXT(20) NOT NULL PRIMARY KEY,
    FullName TEXT(100) NOT NULL,
    NIN TEXT(14) NOT NULL,
    PhoneNumber TEXT(10) NOT NULL,
    InitialDeposit DOUBLE NOT NULL
);
