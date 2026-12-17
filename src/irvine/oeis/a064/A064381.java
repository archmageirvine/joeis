package irvine.oeis.a064;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A064381 Number of subsets of {2,...,n} such that the product of their elements is congruent to 0 (mod n+1).
 * @author Sean A. Irvine
 */
public class A064381 extends CachedSequence {

  // After Alois P. Heinz

  /** Construct the sequence. */
  public A064381() {
    super(2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int modulus = n + 1;
    final Z[] divisors = Jaguar.factor(modulus).divisors();
    final Z[] counts = new Z[modulus + 1];
    for (final Z d : divisors) {
      counts[d.intValue()] = Z.ZERO;
    }
    counts[1] = Z.ONE;
    // To make the product divisible by d, choosing k leaves d/gcd(d,k)
    // to be supplied by earlier elements. Visit large divisors first.
    for (int k = 2; k <= n; ++k) {
      for (int i = divisors.length - 1; i >= 0; --i) {
        final int d = divisors[i].intValue();
        counts[d] = counts[d].add(counts[d / Functions.GCD.i(d, k)]);
      }
    }
    return counts[modulus];
  }
}
