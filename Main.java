/**
 * Main class for CLI-based testing of PersonalPlan and ProPlan classes.
 * Tests all four scenarios from the report testing requirements.
 *
 * @author: Subham Ghimire
 */
public class Main
{
    public static void main(String[] args)
    {
        // PersonalPlan with 64000 token context window and 2 prompts remaining
        PersonalPlan personal = new PersonalPlan("Gemini-3", 300.00, 70, 65000, 2);
        // Create ProPlan with 1000000 token context window and 3 team slots
        ProPlan pro = new ProPlan("Gemini-Pro", 800.0, 540, 1000000, 3);

        // Test 1: Valid prompt execution within context window
        // Short prompt with small expected output, within 64000 token context window
        System.out.println("\n------------------------------------");
        System.out.println("  Test 1: Valid Prompt Execution");
        System.out.println("------------------------------------");
        System.out.println(personal.usePrompt("Explain what is object oriented programming.", 500));

        // Test 2: Prompt rejected due to context limit exceeded
        // Requesting an extremely large output (70000 tokens) which exceeds the 64000 context window
        System.out.println("\n------------------------------------");
        System.out.println("  Test 2: Context Limit Exceeded");
        System.out.println("------------------------------------");
        System.out.println(personal.usePrompt(
                "You are a AAA narrative game director.\n" +
                "\t\tDevelop a complete production-ready narrative indie game\n" +
                "\t\ttitled GATHA set in pre-Rana era Nepal.\n" +
                "\t\tDeliver a full Game Design Document, world-building dossier,\n" +
                "\t\tcomplete three-act story script with branching dialogue,\n" +
                "\t\t20 side quests, character bible, technical implementation\n" +
                "\t\tnotes, and marketing package.\n" +
                "\t\tWrite in full detail, do not summarize.", 75000));

        // Test 3: Exhausting monthly quota and purchasing more prompts
        System.out.println("\n------------------------------------");
        System.out.println("  Test 3: Exhausting Quota and Purchasing More");
        System.out.println("------------------------------------");
        // Use last remaining prompt (1 left after Test 1)
        System.out.println(personal.usePrompt("What is inheritance in Java?", 300));
        // Quota is now 0, this should fail
        System.out.println(personal.usePrompt("What is polymorphism?", 300));
        // Purchase more prompts
        System.out.println(personal.purchasePrompts(5));
        // Try again after purchasing - should succeed
        System.out.println(personal.usePrompt("What is encapsulation?", 300));

        // Test 4: Pro Plan verifying unlimited prompts with no quota decrement
        System.out.println("\n------------------------------------");
        System.out.println("  Test 4: Pro Plan Unlimited Prompts");
        System.out.println("------------------------------------");
        System.out.println(pro.usePrompt("Generate a full project report for our coursework", 2000));
        System.out.println(pro.usePrompt("prepare unit test questions for Java and OOP.", 1500));
    }
}