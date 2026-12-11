package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts tilings of a strip with bars of arbitrary integer length.
 * @author Gregory Morse
 */
public class AnyBarStripSequence extends Sequence0 {

  private final Z[] mVertical;
  private final Z[] mCounts;
  private boolean mEmpty = true;

  /**
   * Choose the width of the strip.
   * @param width strip width
   */
  public AnyBarStripSequence(final int width) {
    if (width < 0 || width >= Integer.SIZE - 1) {
      throw new IllegalArgumentException("Invalid strip width for subset indices");
    }
    final int size = 1 << width;
    mVertical = new Z[size];
    mCounts = new Z[size];
    final Z[] compositions = new Z[width + 1];
    compositions[0] = Z.ONE;
    if (width > 0) {
      compositions[1] = Z.ZERO;
    }
    for (int k = 2; k <= width; ++k) {
      compositions[k] = compositions[k - 1].add(compositions[k - 2]);
    }
    mVertical[0] = Z.ONE;
    for (int mask = 1; mask < size; ++mask) {
      final int run = mask >>> Integer.numberOfTrailingZeros(mask);
      final int length = Integer.numberOfTrailingZeros(~run);
      mVertical[mask] = compositions[length].multiply(mVertical[run >>> length]);
    }
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ONE;
    }
    // A bit marks a row occupied by a horizontal bar in this column.
    // Each row horizontal in both columns gives a choice of joining
    // or cutting. Apply the tensor product of [[1,1],[1,2]] in place.
    for (int half = 1; half < mCounts.length; half <<= 1) {
      for (int base = 0; base < mCounts.length; base += 2 * half) {
        for (int j = base; j < base + half; ++j) {
          final Z prev = mCounts[j + half];
          mCounts[j] = mCounts[j].add(prev);
          mCounts[j + half] = mCounts[j].add(prev);
        }
      }
    }
    final int full = mCounts.length - 1;
    Z total = Z.ZERO;
    for (int k = 0; k < mCounts.length; ++k) {
      // Vertical bars have length at least two; single cells are
      // counted just once, as horizontal bars of length one.
      mCounts[k] = mCounts[k].multiply(mVertical[full ^ k]);
      total = total.add(mCounts[k]);
    }
    return total;
  }
}
