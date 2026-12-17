package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PrimeIndexChoicesTest extends TestCase {

  public void testRepeatedParts() {
    final int[] p = {2, 2};
    assertEquals(Z.TWO, PrimeIndexChoices.distinct(p, false));
    assertTrue(PrimeIndexChoices.uniqueSet(p, false));
    assertEquals(Z.ZERO, PrimeIndexChoices.distinct(p, true));
    assertEquals(Z.THREE, PrimeIndexChoices.coprime(p));
    assertEquals(Z.THREE, PrimeIndexChoices.multisets(p, false));
    assertEquals(Z.THREE, PrimeIndexChoices.ordered(p, false, true));
    assertEquals(Z.TWO, PrimeIndexChoices.intervals(p));
    assertEquals(Z.TWO, PrimeIndexChoices.positions(new int[] {4}));
  }
}
