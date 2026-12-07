package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a256.A256450;
import junit.framework.TestCase;

/**
 * Checks the factorial-base one-digit filter and its current offset.
 * @author Gregory Morse
 */
public class FactorialOneDigitFilterTest extends TestCase {

  public void testFilter() {
    final A256450 sequence = new A256450();
    assertEquals(0, sequence.getOffset());
    for (long n = 1; n < 800; ++n) {
      long residue = n;
      for (long radix = 2; residue != 0; ++radix) {
        if (residue % radix == 1) {
          assertEquals(Z.valueOf(n), sequence.next());
          break;
        }
        residue /= radix;
      }
    }
  }
}
