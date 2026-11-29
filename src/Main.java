import java.io.*;

void main() {

    //prints a simple menu for the user to navigate
    IO.println("Hello, and welcome to a repository of some of the projects I have created!");
    IO.println("Select action:\n1 - See Programs\n2 - See Read-Only Programs\n3 - Quit");

    //gets the action
    int action = integerInput();
    action = validateInput(action, 1, 3);

    //keeps the program running unless the user wants to quit
    while(action != 3) {
        //view programs that the user can run and interact with
        int choice = -1;

        while (action == 1 && choice != 7) {
            IO.println("\nSelect program:" +
                    "\n1 - Basic Calculator" +
                    "\n2 - Pascal's Pyramid" +
                    "\n3 - Connect Four" +
                    "\n4 - Vet Database (Not Interactive)" +
                    "\n5 - Echo Server (Will end current session)" +
                    "\n6 - Basic Paint" +
                    "\n7 - Return to Menu" +
                    "\n8 - Launch GUI Mode");
            choice = integerInput();
            choice = validateInput(choice, 1, 8);
            //space for readability
            IO.println();

            if (choice == 1) {
                try {
                    BasicCalculator.main();
                } catch (Exception e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 2) {
                try {
                    PascalsPyramid.main();
                } catch (Exception e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 3) {
                try {
                    ConnectFour.main();
                } catch (Exception e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 4) {
                try {
                    VetDatabaseRunner.main();
                } catch (Exception e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 5) {
                try {
                    EchoServerRunner.main();
                } catch (Exception e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 6) {
                try {
                    IO.println("A separate window should now open with the program. " +
                            "If you play with it, you can see that it is very buggy, but you can draw a line!" +
                            " And, if you fill the Hex or RGB fields. you can change the background color.");
                    Paint.main(null);
                } catch (Exception e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 8) {
                IO.println("A separate window should now open with GUI modes of some of the programs." +
                        "\nIf you choose to do this, the program must be manually exited with Ctrl + C");
                StartGUI.main();
            }
        }

        while(action == 2 && choice != 4) {
            IO.println("\nNote: These cannot be run since they are written in C++, only read." +
                    "\nSelect program:\n1 - IssueFinder (504 Lines)\n2 - Array Assignment(287 Lines)" +
                    "\n3 - Conditional Assignment (130 Lines)\n4 - Return to Menu");
            choice = integerInput();
            choice = validateInput(choice, 1, 4);
            //space for readability
            IO.println();

            String line;
            if (choice == 1) {
                File file = new File("resources/CAPSFinalProject.txt");
                IO.println(file.getAbsolutePath());
                try(BufferedReader br = new BufferedReader(new FileReader(file.getAbsolutePath()))) {
                    //this is an ANSI escape code that allows output to be in a certain color, in this case it is blue
                    IO.println("\u001B[34m");
                    while((line = br.readLine()) != null) {
                        IO.println(line);
                    }
                    //this is an ANSI escape code that resets output color
                    IO.println("\u001B[0m");
                } catch (IOException e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 2) {
                File file = new File("resources/CAPSArrayAssignment.txt");
                try(BufferedReader br = new BufferedReader(new FileReader(file.getAbsolutePath()))) {
                    IO.println("\u001B[34m");
                    while((line = br.readLine()) != null) {
                        IO.println(line);
                    }
                    IO.println("\u001B[0m");
                } catch (IOException e) {
                    IO.println("Uh oh! Something went wrong. Sorry about that.");
                }
            } else if (choice == 3) {
                File file = new File("resources/CAPSConditionalAssignment.txt");
                try(BufferedReader br = new BufferedReader(new FileReader(file.getAbsolutePath()))) {
                    IO.println("\u001B[34m");
                    while((line = br.readLine()) != null) {
                        IO.println(line);
                    }
                    IO.println("\u001B[0m");
                } catch (IOException e) {
                    IO.println(e.getMessage() + "Uh oh! Something went wrong. Sorry about that.");
                }
            }
        }

        //new iteration
        IO.println("\nSelect action:\n1 - See Programs\n2 - See Read-Only Programs\n3 - Quit\n");
        action = integerInput();
        action = validateInput(action, 1, 3);
    }

}

//a method to return an integer without crashing the program
public int integerInput() {
    int toReturn;
    try {
        toReturn = Integer.parseInt(IO.readln("Action: "));
    } catch (NumberFormatException e) {
        IO.println("Error, please only enter a number");
        toReturn = integerInput();
    }
    return toReturn;
}

//a method to make sure an integer is within a specified range
public int validateInput(int action, int lo, int hi) {
    while (action < lo || action > hi) {
        IO.println("Error, invalid action");
        action = integerInput();
    }
    return action;
}