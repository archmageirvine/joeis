package irvine.oeis.a306;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000085;

/**
 * A306419 Number of set partitions of {1, ..., n} whose blocks are all singletons and pairs, not including {1, n} or {i, i + 1} for any i.
 * @author Gregory Morse
 */
public class A306419 extends Sequence0 {

  private final A000085 mInvolutions = new A000085();
  private final List<Z> mCounts = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size();
    mCounts.add(mInvolutions.next());
    if (n < 3) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    Z choose = Z.ONE;
    for (int k = 0; 2 * k <= n; ++k) {
      final Z cycle = choose.multiply(n).divide(n - k);
      sum = sum.signedAdd((k & 1) == 0, cycle.multiply(mCounts.get(n - 2 * k)));
      choose = choose.multiply(n - 2L * k).multiply(n - 2L * k - 1).divide(k + 1L).divide(n - k);
    }
    return sum;
  }
}
