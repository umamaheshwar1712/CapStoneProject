Feature: WordPress site navigation

  Scenario: Verify WordPress navigation and search flow
    Given User launches Chrome browser
    When User opens URL "https://wordpress.org/"
    Then Page title should be "Blog Tool, Publishing Platform, and CMS – WordPress.org"
    When User hovers on Download & Extend and clicks Get WordPress
    Then Page should contain text "Get WordPress"
    When User clicks on Community and clicks Photo Directory
    And User searches for picture "flowers"
    Then Pictures should be displayed
