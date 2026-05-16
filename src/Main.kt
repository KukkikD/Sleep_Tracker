//Sleep tracker program.
// This program records sleep hours for multiple days.

//Create a class to store sleep data for each day.
class SleepRecord(val day: Int, val hours: Int)

// Create function to get sleep category.
fun getSleepCategory(hours: Int): String {
    return when {
        hours >= 8 -> "Great Sleep!"
        hours >= 6 -> "Good Sleep!"
        hours >= 5 -> "Fair Sleep!"
        hours >= 4 -> "Poor Sleep!"
        else -> "Deprived Sleep!"
    }
}

//Create main function to start program
fun main() {
    // Display welcome message.
    println("Welcome to Sleep Tracker!")
    println("This program helps you track your sleep hours.")

    // Create a list to store all sleep records.
    val records = mutableListOf<SleepRecord>()

    // Create variable to count the day number.
    var day = 1

    // Create variable to control the loop.
    var keepGoing = true

    // Keep asking the user while keepGoing is true.
    while (keepGoing) {
        // Ask user to enter sleep hours.
        print("Enter your sleep hours: ")

        // Receive input from user.
        val input = readlnOrNull()

        //Convert input to integer and prevent crashes from invalid input
        val hours = input?.toIntOrNull()
            if (hours == null) {
                println("Please enter a valid number.")
                continue
            }

        // Create one sleep record for this day.
        val record = SleepRecord(day, hours)

        // Add the record to the list.
        records.add(record)

        // Show sleep hours.
        println("You slept $input hours")

        // Get sleep result from function.
        val result = getSleepCategory(hours)

        // Show sleep category.
        println(result)

        // Show current day record.
        println("Day ${record.day}: ${record.hours} hours")

        // Increase day number for next record.
        day++

        // Ask user if they want to continue.
        print("Do you want to continue? yes/no: ")

        /*Receive user answer safely, remove extra spaces, and convert text to lowercase
        to prevent input errors such as " YES " or "Yes"*/
        val answer = readlnOrNull()?.trim()?.lowercase()

        // Stop loop if answer is not yes.
        if (answer != "yes") {
            keepGoing  = false
        }
    }

    // Display summary title.
    println("Summary:")

    // Create variable to store total sleep hours.
    var totalSleep = 0

    // Show all records and calculate total sleep.
    for (record in records) {
        println("Day ${record.day}: ${record.hours} hours")
        totalSleep += record.hours
    }

    // Check if there is at least one record.
    if (records.size > 0) {
        // Calculate average sleep.
        val average = totalSleep.toDouble() / records.size

        // Show average sleep.
        println("Average sleep: $average hours")
    }

    // Display ending message.
    println("Program ended.")
}