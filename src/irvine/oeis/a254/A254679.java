package irvine.oeis.a254;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.Arrays;
import java.util.Comparator;

/**
 * A254679 Irregular triangle read by rows: row n lists the divisors of n, ordered lexicographically in decimal representation.
 * @author Gregory Morse
 */
public class A254679 extends Sequence1 {

  private long mN = 0;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = Jaguar.factor(++mN).divisors();
      Arrays.sort(mRow, Comparator.comparing(Z::toString));
      mK = 0;
    }
    return mRow[mK++];
  }
}
