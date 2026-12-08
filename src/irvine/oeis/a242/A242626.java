package irvine.oeis.a242;

import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CompositionPartProfile;
import irvine.oeis.Sequence0;

/**
 * A242626 Number T(n,k) of compositions of n, where k is the difference between the number of odd parts and the number of even parts, both counted without multiplicity; triangle T(n,k), n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A242626 extends Sequence0 {

  private final CompositionPartProfile mCounts = new CompositionPartProfile(true);
  private int mN = -1;
  private int mK;
  private int mMax;

  /**
   * Select the column for one fixed difference.
   * @param difference distinct odd minus distinct even part sizes
   * @return the column as a function of the total
   */
  public Function<Long, Z> column(final int difference) {
    return mCounts.column(difference);
  }

  @Override
  public Z next() {
    if (mN < 0 || mK > mMax) {
      ++mN;
      final int parity = mN & 1;
      mK = parity - (int) ((Functions.SQRT.l(4L * (mN - parity) + 1) - 1) / 2);
      mMax = Functions.SQRT.i(mN);
    }
    return mCounts.count(mN, mK++);
  }
}
