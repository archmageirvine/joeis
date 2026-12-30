package irvine.oeis.a127;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A127158 Triangle read by rows: T(n,k) is the number of ordered trees with n edges and having k branches of length 1 starting from the root (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A127158 extends Sequence0 {

  private final IntPredicate mMark;
  private final boolean mEven;
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z> mMarked = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the triangle.
   * @param mark lengths counted at the root
   * @param even restrict columns to half the row index
   */
  protected A127158(final IntPredicate mark, final boolean even) {
    mMark = mark;
    mEven = even;
    mMarked.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A127158() {
    this(j -> j == 1, false);
  }

  private void step() {
    final Z[] row = new Z[mN + 1];
    Arrays.fill(row, Z.ZERO);
    if (mN == 0) {
      row[0] = Z.ONE;
    } else {
      Z marked = Z.ZERO;
      for (int j = 1; j <= mN; ++j) {
        if (mMark.test(j)) {
          // A branch ends at a vertex that does not have exactly one child.
          final int r = mN - j;
          marked = marked.add(r == 0 ? Z.ONE : Functions.CATALAN.z(r).subtract(Functions.CATALAN.z(r - 1)));
        }
      }
      mMarked.add(marked);
      for (int j = 1; j <= mN; ++j) {
        final Z[] prev = mRows.get(mN - j);
        final Z yes = mMarked.get(j);
        final Z no = Functions.CATALAN.z(j - 1).subtract(yes);
        for (int k = 0; k < prev.length; ++k) {
          row[k] = row[k].add(prev[k].multiply(no));
          row[k + 1] = row[k + 1].add(prev[k].multiply(yes));
        }
      }
    }
    mRows.add(row);
  }

  @Override
  public Z next() {
    if (++mK > (mEven ? mN / 2 : mN)) {
      ++mN;
      mK = 0;
      step();
    }
    return mRows.get(mN)[mK];
  }
}
