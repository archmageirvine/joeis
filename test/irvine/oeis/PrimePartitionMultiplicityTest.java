package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test multiplicity counts by enumerating the partitions of seven.
 * @author Gregory Morse
 */
public class PrimePartitionMultiplicityTest extends TestCase {

  public void testSeven() {
    // 7, 5+2 and 3+2+2.
    for (final boolean smallest : new boolean[] {false, true}) {
      for (final boolean odd : new boolean[] {false, true}) {
        final Sequence seq = new PrimePartitionMultiplicity(smallest, odd);
        for (int k = 1; k < 7; ++k) {
          seq.next();
        }
        assertEquals(Z.valueOf(odd ? 1 : smallest ? 4 : 3), seq.next());
      }
    }
  }
}
