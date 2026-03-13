/**
 * AIModel class represents an AI subscription model with basic attributes
 *
 * @author: Subham Ghimire
 */
// This is the parent class for PersonalPlan and ProPlan
public class AIModel 
{
    private String modelName;       // Name of the AI model
    private double price;           // Price in NPR per 1 Lakh tokens
    private int parameterCount;     // Model parameter count in billions
    private int contextWindow;      // Context window size in tokens (e.g., 75000 for 75K)
    private static final int SYSTEM_TOKENS = 100;   // Fixed system token

    // Constructor for AIModel class that initializes all attributes of the AI model
    public AIModel(String modelName, double price, int parameterCount, int contextWindow) 
    {
        this.modelName = modelName;
        this.price = price;
        this.parameterCount = parameterCount;
        this.contextWindow = contextWindow;
    }

    // Returns the name of the AI model
    public String getModelName() 
    {
        return modelName;
    }

    // Returns the price in NPR per 1 Lakh tokens
    public double getPrice() 
    {
        return price;
    }

    // Returns the parameter count in billions
    public int getParameterCount() 
    {
        return parameterCount;
    }

    // Returns the context window size in tokens
    public int getContextWindow() 
    {
        return contextWindow;
    }

    // Calculates total token usage including system tokens
    // Input tokens are estimated from prompt length, output tokens are provided manually
    public int calculateTokenUsage(int inputTokens, int expectedOutputTokens) 
    {
        return inputTokens + expectedOutputTokens + SYSTEM_TOKENS;
    }

    // Returns a formatted string containing all model information
    public String display() 
    {
        return "\n------------------------------------\n" +
               "Model Name      : " + modelName + "\n" +
               "Price           : NPR " + price + " per 1 Lakh tokens\n" +
               "Parameter Count : " + parameterCount + " billion\n" +
               "Context Window  : " + contextWindow + " tokens\n" +
               "------------------------------------\n";
    }
}
