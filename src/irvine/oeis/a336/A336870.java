package irvine.oeis.a336;

import java.util.Arrays;
import java.util.BitSet;
import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A336870 Irregular triangle read by rows where T(n,k) is the number of divisors d of the superprimorial A006939(n) with k prime factors (counting multiplicity), such that d and A006939(n)/d both have distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336870 extends Sequence0 {

  private int mN = -1;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  private void count(final int[] bounds, final int i, final BitSet left, final BitSet right, final int weight) {
    if (i == bounds.length) {
      mRow[weight] = mRow[weight].add(1);
      return;
    }
    for (int x = 0; x <= bounds[i]; ++x) {
      final int y = bounds[i] - x;
      if (!left.get(x) && !right.get(y)) {
        left.set(x, x != 0);
        right.set(y, y != 0);
        count(bounds, i + 1, left, right, weight + x);
        left.clear(x);
        right.clear(y);
      }
    }
  }

  /**
   * Prime multiplicities in ascending order.
   * @param n row index
   * @return multiplicities
   */
  protected int[] bounds(final int n) {
    return IntStream.rangeClosed(1, n).toArray();
  }

  Z[] nextRow() {
    return row(++mN);
  }

  Z[] row(final int n) {
    final int[] bounds = bounds(n);
    mRow = new Z[1 + Arrays.stream(bounds).sum()];
    Arrays.fill(mRow, Z.ZERO);
    count(bounds, 0, new BitSet(), new BitSet(), 0);
    return mRow;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      nextRow();
      mK = 0;
    }
    return mRow[mK++];
  }
}
