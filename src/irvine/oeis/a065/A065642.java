package irvine.oeis.a065;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * A065642 a(1) = 1; for n &gt; 1, a(n) = Min {m &gt; n | m has same prime factors as n ignoring multiplicity}.
 * @author Sean A. Irvine
 */
public class A065642 extends AbstractSequence implements DirectSequence {

  private int mN;

  /** Construct the sequence. */
  public A065642() {
    super(1);
    mN = 0;
  }

  @Override
  public Z a(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    if (fs.omega() == 1) {
      // Handle prime powers directly, n=p^k -> p^(k+1)
      // This is only for efficiency
      return fs.toZArray()[0].multiply(n);
    }
    final Z[] primes = fs.toZArray();
    Arrays.sort(primes);
    return successor(n, primes);
  }

  /**
   * Return the next number with the same prime support, without refactoring.
   * @param n positive integer
   * @param primes its distinct prime divisors, in increasing order
   * @return the least greater integer with the same prime support, or 1 for n = 1
   */
  public static Z successor(final Z n, final Z[] primes) {
    if (primes.length == 0) {
      return Z.ONE;
    }
    Z radical = Z.ONE;
    for (final Z p : primes) {
      radical = radical.multiply(p);
    }
    // Terms with this prime support are radical times a product of the
    // listed primes. Enumerate only those products below the best bound.
    final Z limit = n.divide(radical);
    return successor(primes, primes.length - 1, Z.ONE, limit, limit.multiply(primes[0])).multiply(radical);
  }

  private static Z successor(final Z[] primes, final int i, final Z start, final Z limit, final Z bound) {
    if (start.compareTo(limit) > 0) {
      return start.min(bound);
    }
    Z best = bound;
    if (i == 0) {
      Z v = start;
      do {
        v = v.multiply(primes[0]);
      } while (v.compareTo(limit) <= 0);
      return v.min(best);
    }
    for (Z v = start; v.compareTo(best) < 0; v = v.multiply(primes[i])) {
      best = successor(primes, i - 1, v, limit, best);
    }
    return best;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(Z.valueOf(++mN));
  }

}
