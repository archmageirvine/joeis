package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts compositions whose neighboring parts differ by a factor of two, with options for equal parts or forbidding increases.
 * @author Gregory Morse
 */
public class PowerOfTwoNeighborCompositions extends Sequence0 {

  private final boolean mEqual;
  private final boolean mDecreasing;
  private final List<Z[]> mEnding = new ArrayList<>();
  private final List<Z> mTotals = new ArrayList<>();
  private int mN = -1;

  /**
   * Choose the allowed steps between parts.
   * @param equal allow equal neighboring parts
   * @param decreasing disallow an increase between neighboring parts
   */
  protected PowerOfTwoNeighborCompositions(final boolean equal, final boolean decreasing) {
    mEqual = equal;
    mDecreasing = decreasing;
    mEnding.add(new Z[0]);
    mTotals.add(Z.ONE);
  }

  private Z ending(final int n, final int k) {
    final Z[] row = mEnding.get(n);
    return k >= 0 && k < row.length ? row[k] : Z.ZERO;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Divide all parts by their common odd part. The remaining parts are powers of two.
    final Z[] row = new Z[Integer.SIZE - Integer.numberOfLeadingZeros(mN)];
    Z total = Z.ZERO;
    for (int k = 0; k < row.length; ++k) {
      final int rest = mN - (1 << k);
      Z c = rest == 0 ? Z.ONE : ending(rest, k + 1);
      if (!mDecreasing) {
        c = c.add(ending(rest, k - 1));
      }
      if (mEqual) {
        c = c.add(ending(rest, k));
      }
      row[k] = c;
      total = total.add(c);
    }
    mEnding.add(row);
    mTotals.add(total);
    for (int d = 3; d <= mN; d += 2) {
      if (mN % d == 0) {
        total = total.add(mTotals.get(mN / d));
      }
    }
    return total;
  }
}
