package irvine.oeis.a005;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000081;

/**
 * A005200 Total number of fixed points in rooted trees with n nodes.
 * @author Sean A. Irvine
 */
public class A005200 extends Sequence1 {

  protected final A000081 mTrees = new A000081();
  protected final List<Z> mF = new ArrayList<>();

  {
    mF.add(Z.ZERO);
  }

  @Override
  public Z next() {
    final int n = mF.size();
    Z sum = mTrees.a(n);
    for (int k = 1; k < n; ++k) {
      final Z t = 2 * k <= n ? mTrees.a(n - 2 * k) : Z.ZERO;
      sum = sum.add(mTrees.a(n - k).subtract(t).multiply(mF.get(k)));
    }
    mF.add(sum);
    return sum;
  }
}
