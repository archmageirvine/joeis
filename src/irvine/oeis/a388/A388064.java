package irvine.oeis.a388;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a077.A077285;

/**
 * A388064 Total number of parts in all partitions of n with designated summands.
 * @author Gregory Morse
 */
public class A388064 extends Sequence0 {

  private final A077285 mPartitions = new A077285();
  private final List<Z> mCounts = new ArrayList<>();
  private final List<Long> mWeights = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size();
    mCounts.add(mPartitions.next());
    long weight = 0;
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        // Logarithmic derivative of 1 + t/(1-t)^2 = (1+t^3)/((1+t)(1-t)^2).
        weight += 2 + ((d & 1) == 0 ? 1 : -1) * (d % 3 == 0 ? -2 : 1);
      }
    }
    mWeights.add(weight);
    Z sum = Z.ZERO;
    for (int i = 1; i <= n; ++i) {
      sum = sum.add(mCounts.get(n - i).multiply(mWeights.get(i)));
    }
    return sum;
  }
}
