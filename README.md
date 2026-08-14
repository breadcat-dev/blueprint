# Blueprint - Lightweight & Reliable config library for Java 
![Status](https://img.shields.io/badge/status-deprecated-lightgrey)

### Part of my TANK Series

## Status

EXPERIMENTAL - API might change in the future

## What it does
- Lightweight JSON-based config system built on Jackson
- Supports hierarchical config sections
- Read-only configuration objects with builder-based creation
- Pretty-printed JSON output

## Examples

Loading and Saving
```java
Config config = ConfigManager.load(Path.of("./config.json"));

Config window = config.getSection("window");
String title = window.getString("title");
int width = window.getInt("width");
int height = window.getInt("height");
boolean vsync = window.getBoolean("vsync");

Config save = ConfigManager.builder()
        .setSection("window",
                w -> 
                        w.setString("title", title)
                        .setInt("width", width / 2)
                        .setInt("height", height / 2)
                        .setBoolean("vsync", vsync)
        )
        .build();
ConfigManager.save(save, Path.of("./save.json"));
```

(config.json)
```json
{
  "window":
  {
    "title": "hello",
    "width": 800,
    "height": 450,

    "vsync": true
  }
}
```

(save.json)
```json
{
  "window" : {
    "title" : "hello",
    "width" : 400,
    "height" : 225,
    "vsync" : true
  }
}
```

## Dependencies
- Jackson: `com.fasterxml.jackson.core:jackson-databind:2.22.0` [Github](https://github.com/FasterXML/jackson)
