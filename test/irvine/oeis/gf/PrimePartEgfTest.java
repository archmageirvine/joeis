package irvine.oeis.gf;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the prime part products at degree five.
 * @author Gregory Morse
 */
public class PrimePartEgfTest extends TestCase {

  public void testParts() {
    // At degree five the possible sizes are 5 and 2+3.
    assertEquals(Z.valueOf(11), new PrimePartEgf(true, false).get(5, 5));
    assertEquals(Z.valueOf(44), new PrimePartEgf(true, true).get(5, 5));
    assertEquals(Z.valueOf(6), new PrimePartEgf(false, true).get(4, 4));
    assertEquals(Z.ZERO, new PrimePartEgf(true, true).get(4, 4));
  }
}
