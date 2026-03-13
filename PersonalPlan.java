/**
 * PersonalPlan class represents a personal subscription plan for AI models.
 * This class extends AIModel and adds prompt quota management.
 *
 * @author: Subham Ghimire
 */
public class PersonalPlan extends AIModel
{
    private int promptsRemaining;   // Number of prompts remaining in monthly quota

    // Constructor for PersonalPlan class
    // Initializes parent class attributes and the prompts remaining
    public PersonalPlan(String modelName, double price, int parameterCount,
                        int contextWindow, int promptsRemaining)
    {
        // Call parent class constructor
        super(modelName, price, parameterCount, contextWindow);
        this.promptsRemaining = promptsRemaining;
    }

    // Accessor method for prompts remaining
    // Returns the number of prompts remaining in the monthly quota
    public int getPromptsRemaining()
    {
        return promptsRemaining;
    }

    // Method to purchase additional prompts
    // Validates that the number of prompts is positive before adding
    public String purchasePrompts(int prompts)
    {
        if (prompts < 0)
        {
            return "Error: Please enter a positive value or consider upgrading to Pro Plan.";
        }
        else if (prompts == 0)
        {
            return "Error: Please enter a value greater than zero.";
        }
        else
        {
            promptsRemaining += prompts;
            return "Success: " + prompts + " prompts added. Total prompts remaining: " + promptsRemaining;
        }
    }

    // Method to use a prompt wgere input tokens are auto-estimated from prompt text length
    // Checks context window limit first, then checks quota before processing
    public String usePrompt(String promptText, int expectedOutputTokens)
    {
        // Estimated input tokens from prompt text length (1 token per 4 characters)
        int inputTokens = promptText.length() / 4;

        // Calculate total token usage including system tokens
        int totalTokens = calculateTokenUsage(inputTokens, expectedOutputTokens);

        // Check if total tokens exceed the context window
        if (totalTokens > getContextWindow())
        {
            return "\n------------------------------------\n" +
                    "Prompt          : " + promptText + "\n" +
                    "Input Tokens    : " + inputTokens + "\n" +
                    "Output Tokens   : " + expectedOutputTokens + "\n" +
                    "System Tokens   : 100\n" +
                    "Total Tokens    : " + totalTokens + "\n" +
                    "Context Window  : " + getContextWindow() + " tokens\n" +
                    "Error           : Context limit exceeded.\n" +
                    "------------------------------------\n";
        }
        // Check if monthly quota is exhausted
        else if (promptsRemaining == 0)
        {
            return "Error: Monthly prompt limit reached. Please purchase additional prompts or wait for next month.";
        }
        else
        {
            promptsRemaining--;
            return "\n------------------------------------\n" +
                    "Prompt          : " + promptText + "\n" +
                    "Input Tokens    : " + inputTokens + "\n" +
                    "Output Tokens   : " + expectedOutputTokens + "\n" +
                    "System Tokens   : 100\n" +
                    "Total Tokens    : " + totalTokens + "\n" +
                    "Prompts Left    : " + promptsRemaining + "\n" +
                    "------------------------------------\n";
        }
    }

    // Display method to show all PersonalPlan details
    // Overrides the parent class method and adds prompt information
    @Override
    public String display()
    {
        return "\n------------------------------------\n" +
                "Plan Type       : Personal Plan\n" +
                "Model Name      : " + getModelName() + "\n" +
                "Price           : NPR " + getPrice() + " per 1 Lakh tokens\n" +
                "Parameter Count : " + getParameterCount() + " billion\n" +
                "Context Window  : " + getContextWindow() + " tokens\n" +
                "Prompts Left    : " + promptsRemaining + "\n" +
                "------------------------------------\n";
    }
}