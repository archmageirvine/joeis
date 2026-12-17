package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Solid tableaux on the product of a hook and a chain.
 * @author Gregory Morse
 */
public class SolidTableauHook extends Sequence0 {

  // Each arm is a weakly decreasing tuple of heights. In lexicographic
  // order the tuples for a smaller height bound form an initial segment.
  private static final class Arm {
    private final int[] mParts;
    private final List<int[]> mParents = new ArrayList<>();
    private int[][] mChoose = {{1}};

    private Arm(final int length) {
      mParts = new int[length];
      mParents.add(new int[0]);
    }

    private void append(final int i, final int height) {
      if (i < mParts.length) {
        for (int j = 0; j <= height; ++j) {
          mParts[i] = j;
          append(i + 1, j);
        }
      } else {
        final int[] parents = new int[i];
        int k = 0;
        for (int j = 0; j < i; ++j) {
          if (mParts[j] > (j + 1 == i ? 0 : mParts[j + 1])) {
            // Decreasing part j skips one block of possible suffixes.
            parents[k++] = mParents.size() - mChoose[mParts[j] - 1][i - j - 1];
          }
        }
        mParents.add(Arrays.copyOf(parents, k));
      }
    }

    private void grow(final int height) {
      if (mParts.length > 0) {
        mChoose = Arrays.copyOf(mChoose, height);
        final int[] row = new int[mParts.length];
        row[0] = 1;
        for (int j = 1; j < row.length; ++j) {
          row[j] = height == 1 ? 1 : Math.addExact(row[j - 1], mChoose[height - 2][j]);
        }
        mChoose[height - 1] = row;
        mParts[0] = height;
        append(1, height);
      }
    }
  }

  private final Arm mA;
  private final Arm mB;
  private Z[][] mCounts = {{Z.ONE}};
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param a length of one arm excluding the common column
   * @param b length of the other arm excluding the common column
   */
  public SolidTableauHook(final int a, final int b) {
    mA = new Arm(a);
    mB = a == b ? mA : new Arm(b);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mA.grow(mN);
    if (mA != mB) {
      mB.grow(mN);
    }
    // A corner deletion either lowers the common column (previous layer)
    // or lowers a part of one arm (an earlier entry in this layer).
    mCounts = Arrays.copyOf(mCounts, mA.mParents.size());
    for (int i = 0; i < mCounts.length; ++i) {
      final int length = mA == mB ? i + 1 : mB.mParents.size();
      final Z[] row = mCounts[i] == null ? new Z[length] : Arrays.copyOf(mCounts[i], length);
      mCounts[i] = row;
      for (int j = 0; j < length; ++j) {
        Z sum = row[j] == null ? Z.ZERO : row[j];
        for (final int x : mA.mParents.get(i)) {
          sum = sum.add(mA == mB && x < j ? mCounts[j][x] : mCounts[x][j]);
        }
        for (final int y : mB.mParents.get(j)) {
          sum = sum.add(row[y]);
        }
        row[j] = sum;
      }
    }
    return mCounts[mCounts.length - 1][mB.mParents.size() - 1];
  }

  /**
   * Count tableaux of a single height.
   * @param n common height
   * @param a first arm length
   * @param b second arm length
   * @return count
   */
  public static Z count(final int n, final int a, final int b) {
    final SolidTableauHook seq = new SolidTableauHook(a, b);
    seq.skip(n);
    return seq.next();
  }
}
