package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.oeis.a280.A280864;
import irvine.oeis.a338.A338338;
import junit.framework.TestCase;

/**
 * Test the prime-run window directly and compare the two-run specialization.
 * @author Gregory Morse
 */
public class GreedyPrimeRunsTest extends TestCase {

  public void testThree() {
    final Sequence actual = new A338338();
    final Set<Long> used = new HashSet<>();
    final Fast prime = new Fast();
    final long[] last = new long[3];
    for (int n = 0; n < 180; ++n) {
      long expected = 0;
      while (true) {
        ++expected;
        if (used.contains(expected)) {
          continue;
        }
        boolean valid = true;
        for (long p = 2; p <= last[0] && valid; ++p) {
          if (last[0] % p == 0 && prime.isPrime(p)) {
            final boolean complete = n >= 3 && last[1] % p == 0 && last[2] % p == 0;
            valid = (expected % p == 0) != complete;
          }
        }
        if (valid) {
          break;
        }
      }
      assertEquals(expected, actual.next().longValueExact());
      used.add(expected);
      last[2] = last[1];
      last[1] = last[0];
      last[0] = expected;
    }
  }

  public void testTwo() {
    final Sequence original = new A280864();
    final Sequence optimized = new GreedyPrimeRuns(2, GreedyPrimeRuns.Rule.EXACT);
    for (int k = 0; k < 1500; ++k) {
      assertEquals(original.next(), optimized.next());
    }
  }
}
