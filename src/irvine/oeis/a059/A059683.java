package irvine.oeis.a059;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A059683 Triangle T(n,k) giving number of 3 X k polyominoes with n cells (n &gt;= 3, 1&lt;=k&lt;=n-2).
 * @author Gregory Morse
 */
public class A059683 extends AbstractSequence {

  private final int mHeight;
  private final int mMask;
  private int mN;
  private int mK = 0;
  private int[] mColumns;
  private Z[] mRow = new Z[0];

  protected A059683(final int height) {
    super(height);
    mHeight = height;
    mMask = (1 << height) - 1;
    mN = height - 1;
  }

  /** Construct the sequence. */
  public A059683() {
    this(3);
  }

  private boolean minimal(final int width, final boolean reverse, final boolean flip) {
    for (int k = 0; k < width; ++k) {
      final int c = mColumns[reverse ? width - 1 - k : k];
      final int other = flip ? Integer.reverse(c) >>> (Integer.SIZE - mHeight) : c;
      if (mColumns[k] != other) {
        return mColumns[k] < other;
      }
    }
    return true;
  }

  private void visit(final int[] left, final int k, final int bit) {
    if (k >= 0 && k < left.length && (left[k] & bit) != 0) {
      left[k] ^= bit;
      visit(left, k, bit << 1);
      visit(left, k, bit >>> 1);
      visit(left, k - 1, bit);
      visit(left, k + 1, bit);
    }
  }

  private boolean connected(final int width) {
    final int[] left = Arrays.copyOf(mColumns, width);
    visit(left, 0, Integer.lowestOneBit(left[0]));
    for (final int c : left) {
      if (c != 0) {
        return false;
      }
    }
    return true;
  }

  private void search(final int k, final int remaining, final int rows, final int prev) {
    if (remaining == 0) {
      // Only the two axis reflections and their product, even for squares.
      if (rows == mMask && minimal(k, false, true) && minimal(k, true, false) && minimal(k, true, true) && connected(k)) {
        mRow[k - 1] = mRow[k - 1].add(1);
      }
    } else if (k < mRow.length && remaining >= Integer.bitCount(mMask ^ rows)) {
      for (int c = 1; c <= mMask; ++c) {
        if ((c & prev) != 0 && Integer.bitCount(c) <= remaining) {
          mColumns[k] = c;
          search(k + 1, remaining - Integer.bitCount(c), rows | c, c);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = new Z[++mN - mHeight + 1];
      Arrays.fill(mRow, Z.ZERO);
      mColumns = new int[mRow.length];
      search(0, mN, 0, mMask);
      mK = 0;
    }
    return mRow[mK++];
  }
}
