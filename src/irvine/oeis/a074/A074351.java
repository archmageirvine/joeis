package irvine.oeis.a074;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A074351 Number of elements of S_n having order n.
 * @author Sean A. Irvine
 */
public class A074351 extends Sequence1 {

  private int mN = 0;

  // Permutations with all cycle lengths dividing d, by the cycle containing 1.
  private Z dividing(final int d) {
    final Z[] divisors = Jaguar.factor(d).divisors();
    final Z[] counts = new Z[mN + 1];
    counts[0] = Z.ONE;
    for (int n = 1; n <= mN; ++n) {
      Z sum = Z.ZERO;
      for (final Z e : divisors) {
        final int k = n - e.intValue();
        if (k >= 0) {
          sum = sum.add(counts[k].multiply(Functions.FACTORIAL.z(n - 1).divide(Functions.FACTORIAL.z(k))));
        }
      }
      counts[n] = sum;
    }
    return counts[mN];
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(++mN).divisors()) {
      final int d = dd.intValue();
      final int mu = Functions.MOBIUS.i(mN / d);
      if (mu != 0) {
        sum = sum.add(dividing(d).multiply(mu));
      }
    }
    return sum;
  }
}
