package irvine.oeis.a115;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115604 Triangle read by rows: T(n,k) is the number of partitions of n into odd parts in which the smallest part occurs k times (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A115604 extends Sequence1 {

  private final boolean mSmallest;
  private int mN = 0;
  private int mK = 0;

  protected A115604(final boolean smallest) {
    mSmallest = smallest;
  }

  /** Construct the sequence. */
  public A115604() {
    this(true);
  }

  // Partitions into odd parts at least j (smallest) or at most j (largest).
  private final MemoryFunctionInt2<Z> mPartitions = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int j) {
      if (n == 0) {
        return Z.ONE;
      }
      if (j < 1 || (mSmallest && j > n)) {
        return Z.ZERO;
      }
      final Z skip = get(n, j + (mSmallest ? 2 : -2));
      return j > n ? skip : skip.add(get(n - j, j));
    }
  };

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= mN / mK; j += 2) {
      sum = sum.add(mPartitions.get(mN - mK * j, j + (mSmallest ? 2 : -2)));
    }
    return sum;
  }
}
