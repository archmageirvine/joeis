package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.List;

/**
 * A206440 Volume of the last section of the set of partitions of n from the modular table of partitions version "Boxes".
 * @author Gregory Morse
 */
public class A206440 extends Sequence1 {

  private final List<Z> mCounts = new ArrayList<>();
  private final List<Z> mWeights = new ArrayList<>();

  /** Construct the sequence. */
  public A206440() {
    mCounts.add(Z.ONE);
    mWeights.add(Z.ZERO);
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    final Z ones = Functions.PARTITIONS.z(n - 1);
    mCounts.add(Functions.PARTITIONS.z(n).subtract(ones));
    // Sum k^2 times the number of copies of k. For a fixed removal
    // size j, combine the weights of all divisors k >= 2 of j.
    mWeights.add(Functions.SIGMA.z(2, n).subtract(1));
    Z total = ones;
    for (int j = 2; j <= n; ++j) {
      total = total.add(mWeights.get(j).multiply(mCounts.get(n - j)));
    }
    return total;
  }
}
