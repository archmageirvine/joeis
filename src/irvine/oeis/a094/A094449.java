package irvine.oeis.a094;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A094449 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n and having sum of pyramid heights equal to k.
 * @author Gregory Morse
 */
public class A094449 extends Sequence0 {

  private final int mStep;
  private final List<Z[]> mRows = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the distribution.
   * @param dispersed allow horizontal steps at level zero and index by full length
   */
  protected A094449(final boolean dispersed) {
    mStep = dispersed ? 2 : 1;
  }

  /** Construct the sequence. */
  public A094449() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mK > mN / mStep) {
      ++mN;
      mK = 0;
      final Z[] row = new Z[mN / mStep + 1];
      Arrays.fill(row, Z.ZERO);
      if (mN == 0) {
        row[0] = Z.ONE;
      } else if (mStep == 2) {
        final Z[] flat = mRows.get(mN - 1);
        System.arraycopy(flat, 0, row, 0, flat.length);
      }
      // Of the Catalan(j-1) possible arches, just one is a pyramid.
      for (int j = 1; j < row.length; ++j) {
        final Z[] prev = mRows.get(mN - mStep * j);
        final Z other = Functions.CATALAN.z(j - 1).subtract(1);
        for (int k = 0; k < prev.length; ++k) {
          row[k] = row[k].add(prev[k].multiply(other));
          row[k + j] = row[k + j].add(prev[k]);
        }
      }
      mRows.add(row);
    }
    return mRows.get(mN)[mK];
  }
}
