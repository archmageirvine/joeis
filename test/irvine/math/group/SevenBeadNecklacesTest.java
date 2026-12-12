package irvine.math.group;

import irvine.math.group.TripleNecklaces.Rule;
import junit.framework.TestCase;

/**
 * Check the interval counter against the independent cyclic transfer.
 * @author Gregory Morse
 */
public class SevenBeadNecklacesTest extends TestCase {

  public void testIntervals() {
    for (int k = 1; k <= 9; ++k) {
      for (int m = 0; m <= 1; ++m) {
        final boolean mirror = m != 0;
        assertEquals(new TripleNecklaces(k, Rule.SECOND, mirror).count(7), SevenBeadNecklaces.count(k, mirror));
      }
    }
  }
}
