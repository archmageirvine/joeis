package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a103.A103339;
import irvine.oeis.a103.A103340;
import irvine.oeis.a349.A349473;
import irvine.oeis.a349.A349474;
import irvine.oeis.a349.A349497;
import irvine.oeis.a379.A379945;
import irvine.oeis.a379.A379946;

import junit.framework.TestCase;

/**
 * Check harmonic means using literal divisor enumeration and reciprocal sums.
 * @author Gregory Morse
 */
public class HarmonicDivisorFamiliesTest extends TestCase {

  private List<Z> divisors(final long n, final boolean unitary) {
    final List<Z> divs = new ArrayList<>();
    for (long d = 1; d <= n; ++d) {
      if (n % d == 0 && (!unitary || Z.valueOf(d).gcd(Z.valueOf(n / d)).isOne())) {
        divs.add(Z.valueOf(d));
      }
    }
    return divs;
  }

  private Q mean(final List<Z> divs) {
    Q sum = Q.ZERO;
    for (final Z d : divs) {
      sum = sum.add(new Q(Z.ONE, d));
    }
    return new Q(divs.size()).divide(sum);
  }

  public void testUnitaryMeans() {
    final Sequence num = new A103339();
    final Sequence den = new A103340();
    for (int n = 1; n <= 200; ++n) {
      assertEquals(mean(divisors(n, true)), new Q(num.next(), den.next()));
    }
  }

  public void testOmittedDivisors() {
    final Sequence num = new A379945();
    final Sequence den = new A379946();
    for (int n = 2; n <= 80; ++n) {
      final List<Z> divs = divisors(n, false);
      for (int j = 0; j < divs.size(); ++j) {
        final List<Z> remaining = new ArrayList<>(divs);
        remaining.remove(j);
        assertEquals(mean(remaining), new Q(num.next(), den.next()));
      }
    }
  }

  public void testContinuedFractionRows() {
    final Sequence cf = new A349473();
    final Sequence lengths = new A349474();
    final Sequence minima = new A349497();
    for (int n = 1; n <= 100; ++n) {
      final List<Z> row = new ArrayList<>();
      final int len = lengths.next().intValueExact();
      for (int j = 0; j < len; ++j) {
        row.add(cf.next());
      }
      assertEquals(mean(divisors(n, false)), ContinuedFractionUtils.toQ(row));
      assertEquals(Collections.min(row), minima.next());
    }
  }
}
