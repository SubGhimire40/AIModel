/**
 * ProPlan class represents a professional subscription plan for AI models.
 *
 * @author: Subham Ghimire
 */
public class ProPlan extends AIModel 
{
    private int teamSlots;  // Number of available team member slots

    // Constructor for ProPlan class
    // Initializes parent class attributes and the team slots
    public ProPlan(String modelName, double price, int parameterCount, int contextWindow, int teamSlots) 
    {
        // Call parent class constructor
        super(modelName, price, parameterCount, contextWindow);
        this.teamSlots = teamSlots;
    }

    // Returns the number of available team member slots
    public int getTeamSlots() 
    {
        return teamSlots;
    }

    // Method to use a prompt on the Pro Plan
    // Input tokens are auto-estimated from prompt text length
    // Checks context window limit but has no quota decrement
    public String usePrompt(String promptText, int expectedOutputTokens) 
    {
        // Estimate input tokens from prompt text length (1 token per 4 characters)
        int inputTokens = promptText.length() / 4;

        // Calculate total token usage including system tokens
        int totalTokens = calculateTokenUsage(inputTokens, expectedOutputTokens);

        // Check if total tokens exceed the context window
        if (totalTokens > getContextWindow()) 
        {
            return "Error: Context limit exceeded.\n" +
                   "Input Tokens    : " + inputTokens + "\n" +
                   "Output Tokens   : " + expectedOutputTokens + "\n" +
                   "System Tokens   : 100\n" +
                   "Total Tokens    : " + totalTokens + "\n" +
                   "Context Window  : " + getContextWindow() + " tokens\n";
        }
        else 
        {
            return "\n------------------------------------\n" +
                   "Prompt          : " + promptText + "\n" +
                   "Input Tokens    : " + inputTokens + "\n" +
                   "Output Tokens   : " + expectedOutputTokens + "\n" +
                   "System Tokens   : 100\n" +
                   "Total Tokens    : " + totalTokens + "\n" +
                   "Prompts Left    : Unlimited\n" +
                   "------------------------------------\n";
        }
    }

    // Method to add a team member
    // Decreases available team slots if slots are available
    public String addTeamMember(String memberName) 
    {
        if (teamSlots > 0) 
        {
            teamSlots--;
            return "Success: Team member '" + memberName + "' added successfully. Available slots: " + teamSlots;
        } 
        else 
        {
            return "Error: No available team slots. Cannot add member '" + memberName + "'.";
        }
    }

    // Method to remove a team member
    // Increases available team slots when a member is removed
    public String removeTeamMember(String memberName) 
    {
        teamSlots++;
        return "Success: Team member '" + memberName + "' removed successfully. Available slots: " + teamSlots;
    }

    // Display method to show all ProPlan details
    // Overrides the parent class method and adds team slot information
    @Override
    public String display() 
    {
        return "\n------------------------------------\n" +
               "Plan Type       : Pro Plan\n" +
               "Model Name      : " + getModelName() + "\n" +
               "Price           : NPR " + getPrice() + " per 1 Lakh tokens\n" +
               "Parameter Count : " + getParameterCount() + " billion\n" +
               "Context Window  : " + getContextWindow() + " tokens\n" +
               "Team Slots Left : " + teamSlots + "\n" +
               "------------------------------------\n";
    }
}
