package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class CityBlockStripTest extends TestCase {

  public void testStrips() {
    for (int min = 0; min <= 1; ++min) {
      for (int max = 2; max <= 5; ++max) {
        final CityBlockMatches slow = new CityBlockMatches(min, max);
        final CityBlockStrip fast = new CityBlockStrip(min, max);
        for (int width = 1; width <= 3; ++width) {
          for (int height = width; height <= (max > 3 ? 3 : 5); ++height) {
            assertEquals(slow.matrixElement(width, height), fast.matrixElement(height, width));
            assertEquals(slow.matrixElement(height, width), fast.matrixElement(width, height));
          }
        }
      }
    }
  }
}
