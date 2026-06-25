package cat.breadcat.blueprint;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Path;

public final class ConfigManager
{
    private static final ObjectMapper mapper = new ObjectMapper();


    public static Config load(Path path)
    {
        try
        {
            JsonNode data = mapper.readTree(path.toFile());

            return new Config(data);
        }
        catch (Exception e)
        {
            throw new RuntimeException("Failed to load Config: " + path, e);
        }
    }

    public static void save(Config config, Path path)
    {
        try
        {
            mapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), config.raw());
        }
        catch (Exception e)
        {
            throw new RuntimeException("Failed to save config: " + path, e);
        }
    }

    public static ConfigBuilder builder()
    {
        return new ConfigBuilder(mapper.createObjectNode());
    }
}
