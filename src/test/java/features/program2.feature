
  Feature: Application Login

    Background:
   # Execution order --> Before -> Background -> Scenario -> After

    @regeration
    Scenario: Admin Page default login
      Given User is on NetBanking landing page
      When User login into application with "admin" and password "1234"
      Then Home page is displayed

      #Reusable

    @regeration @NetBanking
    Scenario: User Page default login
      Given User is on NetBanking landing page
      When User login into application with "user" and password 5678
      Then Home page is displayed
      And Cards are displayed

    @smokeTest @regeration @Mortgage
    Scenario Outline: User Page default login
      Given User is on NetBanking landing page
      When User login into application with "<Username>" and password "<Password>"
      Then Home page is displayed
      And Cards are displayed

      Examples:
        | Username | Password |
        | User1    | Pass1    |
        | User2    | Pass2    |
        | user3    | Pass3    |

      @smokeTest
    Scenario: User Page default sign up
      Given User is on practice landing page

      When User login into application
        | Durgesh           |
        | Sawant            |
        | durgesh.gmail.com |
        | 9876543210        |

      Then Home page is displayed
      And Cards are displayed


