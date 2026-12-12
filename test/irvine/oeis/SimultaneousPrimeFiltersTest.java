package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import junit.framework.TestCase;

/**
 * Tests simultaneous prime predicates against independent trial division.
 * @author Gregory Morse
 */
public class SimultaneousPrimeFiltersTest extends TestCase {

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
    final FilterSequence seq = new FilterSequence(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(2)) && ExactPrimePredicate.is(k.multiply(3).add(2)));
    for (int n = 1; n <= 10000; ++n) {
      if (prime(n) && prime(n + 2) && prime(3 * n + 2)) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }

  public void testMixedTuple() {
    final FilterSequence seq = new FilterSequence(1, new A000027(), k -> !ExactPrimePredicate.is(k.multiply(10).add(1))
      && ExactPrimePredicate.is(k.multiply(10).add(3)) && ExactPrimePredicate.is(k.multiply(10).add(7))
      && ExactPrimePredicate.is(k.multiply(10).add(9)));
    for (int n = 1; n <= 10000; ++n) {
      if (!prime(10 * n + 1) && prime(10 * n + 3) && prime(10 * n + 7) && prime(10 * n + 9)) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }
}
