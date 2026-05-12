package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Region;

import java.io.IOException;
import java.net.URL;

public class FxmlLoader
{
  public static Region load(String fxmlFile)
  {
    URL resource = FxmlLoader.class.getResource(fxmlFile);
    if (resource == null)
      throw new IllegalStateException("FXML not found: " + fxmlFile);

    try
    {
      FXMLLoader loader = new FXMLLoader(resource);
      return loader.load();
    }
    catch (IOException e)
    {
      throw new RuntimeException("Failed to load FXML: " + fxmlFile, e);
    }
  }
}

