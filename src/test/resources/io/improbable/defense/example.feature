Feature: Testing the Communication Layout application for providing the largest network

  Scenario: The example
    Given an example scenario
    When all step definitions are implemented
    Then the scenario passes

  Scenario: The sample communication layout returns 3
    Given a CSV file describes the units' connection as listed
    """
    Alpha,Bravo
    Bravo,Alpha, SAT1
    SAT1,Bravo , Charlie
    Charlie, SAT1
    Delta ,Zulu
    Zulu,Delta, SAT2
    SAT2, Zulu
    """
    When the units and their connections are evaluated
    Then the highest number of connections should be 3

  Scenario: The reordering of the sample communication layout returns 3
    Given a CSV file describes the units' connection as listed
    """
    SAT1,Bravo , Charlie
    Alpha,Bravo
    Delta ,Zulu
    Bravo,Alpha, SAT1
    Zulu,Delta, SAT2
    SAT2, Zulu
    Charlie, SAT1
    """
    When the units and their connections are evaluated
    Then the highest number of connections should be 3

  Scenario: Two satellites communicating to each other still gives the proper value of unit communications
    Given a CSV file describes the units' connection as listed
    """
    Alpha,Bravo
    Bravo,Alpha, SAT1
    SAT1,Bravo , Charlie, SAT2
    Charlie, SAT1
    Delta ,Zulu
    Zulu,Delta, SAT2
    SAT2, Zulu, SAT1
    Foxtrot, SAT3
    SAT3, Foxtrot
    """
    When the units and their connections are evaluated
    Then the highest number of connections should be 5

  Scenario: Another layout returns 4
    Given a CSV file describes the units' connection as listed
    """
    Alpha,Bravo
    Bravo,Alpha, SAT1
    SAT1,Bravo , Charlie
    Charlie, SAT1
    Echo, Charlie
    Delta ,Zulu
    Zulu,Delta, SAT2
    SAT2, Zulu
    """
    When the units and their connections are evaluated
    Then the highest number of connections should be 4

  Scenario: The second set of connections is higher than the first set
    Given a CSV file describes the units' connection as listed
    """
    Alpha,Bravo
    Bravo,Alpha, SAT1
    SAT1,Bravo , Charlie
    Charlie, SAT1
    Delta ,Zulu
    Zulu,Delta, SAT2
    SAT2, Zulu
    Foxtrot, Gamma, SAT2
    Gamma, Foxtrot
    """
    When the units and their connections are evaluated
    Then the highest number of connections should be 4

  Scenario: An empty layout returns 0
    Given a CSV file describes the units' connection as listed
    """
    """
    When the units and their connections are evaluated
    Then the highest number of connections should be 0

  Scenario: Empty lines do not impact the implementation
    Given a CSV file describes the units' connection as listed
    """
    Alpha,Bravo
    Bravo,Alpha, SAT1
    SAT1,Bravo , Charlie
    Charlie, SAT1

    Echo, Charlie
    Delta ,Zulu



    Zulu,Delta, SAT2
    SAT2, Zulu
    """
    When the units and their connections are evaluated
    Then the highest number of connections should be 4

  Scenario: Evaluation a CSV containing a unit with more than twenty characters in name throws an exception
    Given a CSV file describes the units' connection as listed
    """
    Alpha,Brovadoaddtwentycharacters
    Brovadoaddtwentycharacters,Alpha, SAT1
    SAT1,Brovadoaddtwentycharacters , Charlie
    Charlie, SAT1
    Echo, Charlie
    Delta ,Zulu
    Zulu,Delta, SAT2
    SAT2, Zulu
    """
    When the units and their connections are evaluated
    Then a runtime exception should be thrown