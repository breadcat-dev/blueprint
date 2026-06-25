package cat.breadcat.blueprint;

import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.function.Consumer;

public final class ConfigBuilder
{
    private final ObjectNode root;

    public ConfigBuilder(ObjectNode root)
    {
        this.root = root;
    }


    public ConfigBuilder setString(String key, String value)
    {
        root.put(key, value);
        return this;
    }

    public ConfigBuilder setInt(String key, int value)
    {
        root.put(key, value);
        return this;
    }

    public ConfigBuilder setBoolean(String key, boolean value)
    {
        root.put(key, value);
        return this;
    }

    public ConfigBuilder setSection(String key, Consumer<ConfigBuilder> consumer)
    {
        ConfigBuilder child = ConfigManager.builder();
        consumer.accept(child);
        root.set(key, child.root);
        return this;
    }

    public Config build()
    {
        return new Config(root.deepCopy());
    }
}
