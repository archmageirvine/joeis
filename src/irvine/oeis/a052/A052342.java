package irvine.oeis.a052;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A052342 Shifts left under Stirling-Bernoulli transform.
 * @author Sean A. Irvine
 */
public class A052342 extends CachedSequence {

  /** Construct the sequence. */
  public A052342() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, Functions.FACTORIAL.z(k).multiply(Functions.STIRLING2.z(n, k + 1)).multiply(a(k)));
    }
    return sum;
  }
}
