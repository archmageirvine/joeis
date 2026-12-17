package irvine.oeis.a007;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007554 Unique attractor for (RIGHT then MOBIUS) transform.
 * @author Sean A. Irvine
 */
public class A007554 extends CachedSequence {

  /** Construct the sequence. */
  public A007554() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int target = index.intValueExact();
    for (int j = values().size() + getOffset(); j < target; ++j) {
      a(j);
    }
    final int n = target - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(n).divisors()) {
      final int d = dd.intValue();
      sum = sum.add(a(d).multiply(Functions.MOBIUS.i(n / d)));
    }
    return sum;
  }
}
