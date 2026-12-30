package irvine.oeis.a246;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * A246690 Number A(n,k) of compositions of n into parts of the k-th list of distinct parts in the order given by A246688; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A246690 extends A246688 {

  private final boolean mOrdered;
  private final boolean mDiagonal;
  private final List<int[]> mLists = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the array or its main diagonal.
   * @param ordered count compositions instead of partitions
   * @param diagonal return only the diagonal
   */
  protected A246690(final boolean ordered, final boolean diagonal) {
    setOffset(0);
    mOrdered = ordered;
    mDiagonal = diagonal;
  }

  /** Construct the sequence. */
  public A246690() {
    this(true, false);
  }

  private Z count(final int n, final int[] parts) {
    final Z[] c = new Z[n + 1];
    Arrays.fill(c, Z.ZERO);
    c[0] = Z.ONE;
    if (mOrdered) {
      for (int k = 1; k <= n; ++k) {
        for (final int p : parts) {
          if (p <= k) {
            c[k] = c[k].add(c[k - p]);
          }
        }
      }
    } else {
      for (final int p : parts) {
        for (int k = p; k <= n; ++k) {
          c[k] = c[k].add(c[k - p]);
        }
      }
    }
    return c[n];
  }

  @Override
  public Z next() {
    if (mDiagonal) {
      return ++mN == 0 ? Z.ONE : count(mN, nextList());
    }
    if (++mK > mN) {
      mLists.add(++mN == 0 ? new int[0] : nextList());
      mK = 0;
    }
    return count(mK, mLists.get(mN - mK));
  }
}
