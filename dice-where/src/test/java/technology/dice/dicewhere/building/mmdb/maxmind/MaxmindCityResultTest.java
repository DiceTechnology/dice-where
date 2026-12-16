package technology.dice.dicewhere.building.mmdb.maxmind;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import technology.dice.dicewhere.building.mmdb.ipinfo.IpInfoCityResult;

public class MaxmindCityResultTest {

  @Test
  public void leastSpecificDivisionIsoCodeIsTheFirstSubdivisionCode() {
    MaxmindCityResult result =
        new MaxmindCityResult(
            null,
            null,
            null,
            new ArrayList<>(
                Arrays.asList(
                    new MaxmindSubdivisionsDetails(ImmutableMap.of("en", "England"), "ENG"),
                    new MaxmindSubdivisionsDetails(ImmutableMap.of("en", "Devon"), "DEV"))));

    assertEquals("England", result.leastSpecificDivision());
    assertEquals("ENG", result.leastSpecificDivisionIsoCode());
    assertEquals("Devon", result.mostSpecificDivision());
  }

  @Test
  public void leastSpecificDivisionIsoCodeIsNullWithoutSubdivisions() {
    MaxmindCityResult result = new MaxmindCityResult(null, null, null, new ArrayList<>());

    assertNull(result.leastSpecificDivisionIsoCode());
  }

  @Test
  public void ipInfoHasNoLeastSpecificDivisionIsoCode() {
    IpInfoCityResult result = new IpInfoCityResult("CA", "Montreal", "H1A", "Quebec", "6077243");

    assertEquals("Quebec", result.leastSpecificDivision());
    assertNull(result.leastSpecificDivisionIsoCode());
  }
}
