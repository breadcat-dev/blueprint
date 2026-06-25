package cat.breadcat.blueprint;

import com.fasterxml.jackson.databind.JsonNode;

public final class Config
{
    private final JsonNode root;

    public Config(JsonNode root)
    {
        this.root = root;
    }


    private JsonNode getNode(String key)
    {
        JsonNode node = root.path(key);

        if (node.isMissingNode())
            throw new IllegalArgumentException("Missing Node: \"" + key + "\"");

        return node;
    }


    public Config getSection(String key)
    {
        return new Config(getNode(key));
    }

    public String getString(String key)
    {
        return getNode(key).asText();
    }

    public int getInt(String key)
    {
        return getNode(key).asInt();
    }

    public boolean getBoolean(String key)
    {
        return getNode(key).asBoolean();
    }

    public JsonNode raw()
    {
        return root.deepCopy();
    }
}
