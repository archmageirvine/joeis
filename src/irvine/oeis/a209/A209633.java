package irvine.oeis.a209;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A209633 Number of ordered set partitions of the multiset [a,a,1,1,...,1] with two "a" and n "1".
 * @author Gregory Morse
 */
public class A209633 extends Sequence0 {

  private final List<Z> mDivisors = new ArrayList<>();
  private final List<Z> mWeights = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mWeights.size();
    if (n == 0) {
      mDivisors.add(Z.ZERO);
      mWeights.add(Z.ONE);
      return Z.ONE;
    }
    // For a partition with t parts, count 1 + t + binomial(t, 2)
    // plus the number of nonsingleton parts. Factor out the partition g.f.
    final Z d = Functions.SIGMA0.z(n);
    mDivisors.add(d);
    Z pairs = Functions.SIGMA1.z(n).subtract(d);
    for (int k = 1; k < n; ++k) {
      pairs = pairs.add(mDivisors.get(k).multiply(mDivisors.get(n - k)));
    }
    mWeights.add(pairs.divide2().add(d.multiply2()).subtract(1));
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(mWeights.get(k).multiply(Functions.PARTITIONS.z(n - k)));
    }
    return sum;
  }
}
