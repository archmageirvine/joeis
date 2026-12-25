package irvine.oeis.a242;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A242409 Number of plane partitions of n into parts which decrease by 1 along each row and column.
 * @author Gregory Morse
 */
public class A242409 extends Sequence0 {
  private int mN = -1;
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int height, final int width, final int weight) {
      if (weight == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int k = 1; k <= Math.min(height, width); ++k) {
        final long row = (long) k * (2L * height - k + 1) / 2;
        if (row > weight) {
          break;
        }
        sum = sum.add(get(height - 1, k, weight - (int) row));
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int h = 1; h <= mN; ++h) {
      sum = sum.add(mCounts.get(h, h, mN));
    }
    return sum;
  }
}
