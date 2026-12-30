package irvine.oeis.a111;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A111301 Triangle read by rows: T(n,k) is the number of Dyck n-paths containing k even-length descents to ground level.
 * @author Gregory Morse
 */
public class A111301 extends Sequence0 {

  private final boolean mOdd;
  private final List<Z> mOddArches = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the distribution.
   * @param odd count odd instead of even descents to ground
   */
  protected A111301(final boolean odd) {
    mOdd = odd;
  }

  /** Construct the sequence. */
  public A111301() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mK > (mOdd ? mN : mN / 2)) {
      mK = 0;
      ++mN;
      final Z[] row = new Z[(mOdd ? mN : mN / 2) + 1];
      Arrays.fill(row, Z.ZERO);
      if (mN == 0) {
        row[0] = Z.ONE;
        mOddArches.add(Z.ZERO);
      } else {
        Z even = Z.ZERO;
        for (int i = 1; i < mN; ++i) {
          even = even.add(mOddArches.get(i).multiply(Functions.CATALAN.z(mN - i - 1)));
        }
        mOddArches.add(Functions.CATALAN.z(mN - 1).subtract(even));
        for (int j = 1; j <= mN; ++j) {
          final Z odd = mOddArches.get(j);
          final Z all = Functions.CATALAN.z(j - 1);
          final Z marked = mOdd ? odd : all.subtract(odd);
          final Z[] prev = mRows.get(mN - j);
          for (int k = 0; k < prev.length; ++k) {
            row[k] = row[k].add(prev[k].multiply(all.subtract(marked)));
            if (!marked.isZero()) {
              row[k + 1] = row[k + 1].add(prev[k].multiply(marked));
            }
          }
        }
      }
      mRows.add(row);
    }
    return mRows.get(mN)[mK];
  }
}
