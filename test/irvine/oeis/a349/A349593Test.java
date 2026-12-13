package irvine.oeis.a349;

import java.math.BigInteger;

import irvine.math.z.Binomial;
import junit.framework.TestCase;

/**
 * Tests for binomial coefficient periods.
 * @author Gregory Morse
 */
public class A349593Test extends TestCase {

  public void testLeastPeriod() {
    for (int n = 0; n <= 6; ++n) {
      for (int m = 1; m <= 10; ++m) {
        final int length = A349593.period(n, m).intValueExact();
        final long[] residues = new long[2 * length];
        for (int k = 0; k < residues.length; ++k) {
          residues[k] = new BigInteger(Binomial.binomial(k - length, n).toString()).mod(BigInteger.valueOf(m)).longValueExact();
        }
        for (int d = 1; d <= length; ++d) {
          boolean periodic = true;
          for (int k = 0; k < length && periodic; ++k) {
            periodic = residues[k] == residues[k + d];
          }
          assertEquals("n=" + n + ", m=" + m + ", d=" + d, d == length, periodic);
        }
      }
    }
  }
}
