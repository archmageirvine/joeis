package irvine.oeis.a213;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A213048 Number of preferential arrangements of n labeled elements with repetitions allowed.
 * @author Gregory Morse
 */
public class A213048 extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    Z choose = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      choose = choose.multiply(n + k - 1).divide(k);
      sum = sum.add(mCounts.get(n - k).multiply(choose));
    }
    mCounts.add(sum);
    return sum;
  }
}
