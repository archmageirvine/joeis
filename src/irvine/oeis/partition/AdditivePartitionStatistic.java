package irvine.oeis.partition;

import java.util.function.IntUnaryOperator;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;

/**
 * Partitions classified by the sum of a weight evaluated on each part.
 * @author Gregory Morse
 */
public final class AdditivePartitionStatistic {
  private final IntUnaryOperator mWeight;
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int weight) {
      if (n == 0) {
        return weight == 0 ? Z.ONE : Z.ZERO;
      }
      if (k == 0) {
        return Z.ZERO;
      }
      if (k > n) {
        return get(n, n, weight);
      }
      return get(n, k - 1, weight).add(get(n - k, k, weight - mWeight.applyAsInt(k)));
    }
  };

  /**
   * Set the weight of an individual part.
   * @param weight part weight
   */
  public AdditivePartitionStatistic(final IntUnaryOperator weight) {
    mWeight = weight;
  }

  /**
   * Count partitions with a specified weight.
   * @param n integer being partitioned
   * @param weight sum of weights
   * @return count
   */
  public Z count(final int n, final int weight) {
    return mCounts.get(n, n, weight);
  }
}
