package irvine.oeis.a005;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A005749 Cascade-realizable Boolean functions of n variables.
 * @author Sean A. Irvine
 */
public class A005749 extends Sequence1 {

  private final A005613 mSource = new A005613();
  private int mIndex = 0;

  @Override
  public Z next() {
    ++mIndex;
    final int n = mIndex;
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(mSource.a(n - k)));
    }
    return sum;
  }
}
