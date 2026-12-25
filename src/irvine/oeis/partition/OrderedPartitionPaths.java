package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.MemoryFunctionIntArray;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts paths obtained by decreasing one partition part at a time.
 * @author Gregory Morse
 */
public class OrderedPartitionPaths extends Sequence0 {
  private final int mDimension;
  private final boolean mTranspose;
  private int mN = -1;
  private final MemoryFunctionIntArray<Z> mCounts = new MemoryFunctionIntArray<>() {
    @Override
    protected Z compute(final int[] parts) {
      if (parts.length == 0) {
        return Z.ONE;
      }
      final int[] reduced = parts.clone();
      Z total = Z.ZERO;
      for (int i = 0; i < parts.length; ++i) {
        final int lower = i + 1 == parts.length ? 0 : parts[i + 1];
        for (int k = lower; k < parts[i]; ++k) {
          reduced[i] = k;
          total = total.add(get(k == 0 ? Arrays.copyOf(reduced, i) : reduced));
        }
        reduced[i] = parts[i];
      }
      return total;
    }
  };

  /**
   * Choose the fixed side and orientation of the rectangular starting partition.
   * @param dimension fixed side
   * @param transpose whether the number of parts grows instead of their size
   */
  public OrderedPartitionPaths(final int dimension, final boolean transpose) {
    mDimension = dimension;
    mTranspose = transpose;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int[] parts = new int[mTranspose ? mN : mDimension];
    Arrays.fill(parts, mTranspose ? mDimension : mN);
    return mCounts.get(parts);
  }
}
