package irvine.oeis.a402;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402695 a(n) is the maximum number of subsets of an n-element set of positive integers that can be written in the form {x, 2x, 3x, 5x} for some positive integer x.
 * @author Sean A. Irvine
 */
public class A402695 extends Sequence1 {

  private int mN = 0;

  private Z binomial(final long n, final long k) {
    return n < k ? Z.ZERO : Binomial.binomial(n, k);
  }

  // Largest t such that binomial(t, k) <= m.
  private long greedyPick(final Z m, final int k, final long low) {
    long t = Math.max(low, k - 1);
    while (binomial(t + 1, k).compareTo(m) <= 0) {
      ++t;
    }
    return t;
  }

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final long x = greedyPick(n, 3, 2);
    Z rem = n.subtract(binomial(x, 3));
    final long y = greedyPick(rem, 2, 1);
    rem = rem.subtract(binomial(y, 2));
    final Z z = rem;
    return binomial(x - 1, 3).add(binomial(y - 1, 2)).add(binomial(z.subtract(1).longValueExact(), 1));
  }
}
