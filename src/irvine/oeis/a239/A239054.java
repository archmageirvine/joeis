package irvine.oeis.a239;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A239054 Maximum of the partition function on the set of all partitions of n.
 * @author Gregory Morse
 */
public class A239054 extends Sequence1 {

  private final List<Z> mBest = new ArrayList<>(List.of(Z.ONE));

  @Override
  public Z next() {
    final int n = mBest.size();
    Z best = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      best = best.max(mBest.get(n - k).multiply(Functions.PARTITIONS.z(k)));
    }
    mBest.add(best);
    return best;
  }
}
