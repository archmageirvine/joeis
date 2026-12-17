package irvine.oeis.a005;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005415 Number of simple tensors with n external gluons.
 * @author Sean A. Irvine
 */
public class A005415 extends CachedSequence {

  private static Z alphaBar(final int r) {
    if (r == 1) {
      return Z.ZERO;
    }
    if (r == 2) {
      return Z.ONE;
    }
    return Functions.FACTORIAL.z(2 * r - 4).divide(Functions.FACTORIAL.z(r - 2));
  }

  /** Construct the sequence. */
  public A005415() {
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
      sum = sum.add(Binomial.binomial(n - 1, k).multiply(a(k)).multiply(alphaBar(n - k)));
    }
    return sum;
  }
}
