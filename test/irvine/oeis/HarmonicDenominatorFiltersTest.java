package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.DivisorSumSieve;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a348.A348825;
import irvine.oeis.a348.A348826;
import irvine.oeis.a348.A348827;

import junit.framework.TestCase;

/**
 * Check segmented divisor statistics and pruned denominator filters.
 * @author Gregory Morse
 */
public class HarmonicDenominatorFiltersTest extends TestCase {

  public void testDivisorIntervals() {
    final DivisorSumSieve sieve = new DivisorSumSieve(37);
    for (final long start : new long[] {1, 42, 16370, 65530, 6456350}) {
      sieve.sieve(start);
      for (int k = 0; k < 37; ++k) {
        final FactorSequence fs = Jaguar.factor(start + k);
        assertEquals(fs.sigma0AsLong(), sieve.tau(k));
        assertEquals(fs.sigma().longValueExact(), sieve.sigma(k));
      }
    }
  }

  public void testFiltersAgainstDivisorEnumeration() {
    final int limit = 400000;
    final int[] tau = new int[limit + 1];
    final int[] sigma = new int[limit + 1];
    for (int d = 1; d <= limit; ++d) {
      for (int n = d; n <= limit; n += d) {
        ++tau[n];
        sigma[n] += d;
      }
    }
    final Sequence single = new A348825();
    final Sequence doubled = new A348826();
    final Sequence nonsquare = new A348827();
    for (int n = 1; n <= limit; ++n) {
      final long denominator = sigma[n] / Functions.GCD.l(sigma[n], (long) n * tau[n]);
      if (denominator > n) {
        assertEquals(Z.valueOf(n), single.next());
      }
      if (denominator > 2L * n) {
        assertEquals(Z.valueOf(n), doubled.next());
        final long root = Functions.SQRT.l(n);
        if (root * root != n) {
          assertEquals(Z.valueOf(n), nonsquare.next());
        }
      }
    }
    assertTrue(single.next().compareTo(Z.valueOf(limit)) > 0);
    assertTrue(doubled.next().compareTo(Z.valueOf(limit)) > 0);
    assertTrue(nonsquare.next().compareTo(Z.valueOf(limit)) > 0);
  }

  public void testEvenSigmaBranch() {
    final Sequence seq = new A348827();
    while (true) {
      final Z value = seq.next();
      if (!value.divide2().isSquare() || !value.isEven()) {
        final long n = value.longValueExact();
        final FactorSequence fs = Jaguar.factor(n);
        final long sigma = fs.sigma().longValueExact();
        assertEquals(0, sigma & 1);
        assertTrue(sigma / Functions.GCD.l(sigma, n * fs.sigma0AsLong()) > 2 * n);
        assertTrue(n <= 121726800);
        break;
      }
    }
  }
}
