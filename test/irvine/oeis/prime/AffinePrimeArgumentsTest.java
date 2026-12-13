package irvine.oeis.prime;

import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import junit.framework.TestCase;

/**
 * Tests affine-prime wheel ordering, including exceptional small primes.
 * @author Gregory Morse
 */
public class AffinePrimeArgumentsTest extends TestCase {

  private static boolean prime(final int n) {
    if (n < 2) {
      return false;
    }
    for (int d = 2; d * d <= n; ++d) {
      if (n % d == 0) {
        return false;
      }
    }
    return true;
  }

  public void testAffineTuple() {
    final FilterSequence seq = new FilterSequence(1, new AffinePrimeArguments(0, 1, 0, 1, 2, 3, 2),
      k -> ExactPrimePredicate.is(k) && ExactPrimePredicate.is(k.add(2))
        && ExactPrimePredicate.is(k.multiply(3).add(2)));
    for (int n = 0; n < 150000; ++n) {
      if (prime(n) && prime(n + 2) && prime(3 * n + 2)) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }

  public void testObstructedResidues() {
    final AffinePrimeArguments seq = new AffinePrimeArguments(0, 2, 2);
    assertEquals(Z.ZERO, seq.next());
    assertNull(seq.next());
  }

  public void testStartAcrossPeriod() {
    final AffinePrimeArguments seq = new AffinePrimeArguments(30027, 1, 0);
    assertEquals(Z.valueOf(30029), seq.next());
    assertEquals(Z.valueOf(30031), seq.next());
  }
}
