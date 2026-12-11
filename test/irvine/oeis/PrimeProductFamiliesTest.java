package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a258.A258116;
import irvine.oeis.a398.A398954;
import junit.framework.TestCase;

/**
 * Tests for restricted products of primes.
 * @author Gregory Morse
 */
public class PrimeProductFamiliesTest extends TestCase {

  private boolean isPrime(final int n) {
    for (int d = 2; d * d <= n; ++d) {
      if (n % d == 0) {
        return false;
      }
    }
    return n >= 2;
  }

  private void checkProducts(final Sequence seq, final boolean oddIndices) {
    Z term = seq.next();
    for (int n = 1; n <= 300; ++n) {
      int rank = 0;
      boolean allowed = true;
      for (int p = 2; p <= n; ++p) {
        if (isPrime(p)) {
          ++rank;
          if (n % p == 0 && (n % (p * p) == 0 || (oddIndices ? (rank & 1) == 0 : p < 7))) {
            allowed = false;
            break;
          }
        }
      }
      if (allowed) {
        assertEquals(Z.valueOf(n), term);
        term = seq.next();
      }
    }
    assertTrue(term.compareTo(Z.valueOf(300)) > 0);
  }

  public void testDistinctOddParts() {
    checkProducts(new A258116(), true);
  }

  public void testRoughSquarefree() {
    checkProducts(new A398954(), false);
  }
}
