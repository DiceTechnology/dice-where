package technology.dice.dicewhere.building.mmdb.maxmind;

import com.maxmind.db.MaxMindDbConstructor;
import com.maxmind.db.MaxMindDbParameter;
import java.util.Map;
import java.util.Optional;

public class MaxmindSubdivisionsDetails {

  private final Map<String, String> names;
  private final String isoCode;

  @MaxMindDbConstructor
  public MaxmindSubdivisionsDetails(
      @MaxMindDbParameter(name = "names") Map<String, String> names,
      @MaxMindDbParameter(name = "iso_code") String isoCode) {
    this.names = names;
    this.isoCode = isoCode;
  }

  public String getIsoCode() {
    return this.isoCode;
  }

  public String name(String locale) {
    return Optional.of(names.get(locale)).orElse(null);
  }
}
