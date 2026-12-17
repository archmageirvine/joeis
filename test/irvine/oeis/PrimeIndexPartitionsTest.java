package irvine.oeis;

import irvine.oeis.PrimeIndexPartitions.Mode;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PrimeIndexPartitionsTest extends TestCase {

  public void testInclusions() {
    for (final boolean strict : new boolean[] {true, false}) {
      final Sequence none = new PrimeIndexPartitions(strict, true, Mode.NONE);
      final Sequence missing = new PrimeIndexPartitions(strict, true, Mode.MISSING);
      for (int n = 0; n <= 20; ++n) {
        assertTrue(none.next().compareTo(missing.next()) <= 0);
      }
    }
  }
}
