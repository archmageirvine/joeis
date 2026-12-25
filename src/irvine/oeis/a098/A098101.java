package irvine.oeis.a098;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A098101 Number of partitions of 2n for which the square of the largest part equals the sum of the squares of the other parts.
 * @author Gregory Morse
 */
public class A098101 extends Sequence1 {
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int weight) {
      if (n == 0) {
        return weight == 0 ? Z.ONE : Z.ZERO;
      }
      if (k == 0 || weight < n || (long) k * n < weight) {
        return Z.ZERO;
      }
      if (k > n) {
        return get(n, n, weight);
      }
      return get(n, k - 1, weight).add(get(n - k, k, weight - k * k));
    }
  };
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      total = total.add(mCounts.get(2 * mN - k, k, k * k));
    }
    return total;
  }
}
