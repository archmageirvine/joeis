package irvine.oeis.a061;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A061027 Stirling interpolation of f'(x) by (2n+1)-st differences.
 * @author Gregory Morse
 */
public class A061027 extends Sequence1 {

  private Z[] mRow = {Z.ONE};
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK == mRow.length) {
      // Rescale the previous row and add the next odd central difference.
      final int n = 2 * mRow.length;
      final Z[] row = new Z[mRow.length + 1];
      row[0] = Z.ONE;
      for (int k = 1; k < row.length; ++k) {
        row[k] = mRow[k - 1].multiply(n).multiply(n + 1).add(Binomial.binomial(n, k)).subtract(Binomial.binomial(n, k - 2));
      }
      mRow = row;
      mK = 1; // Omit the leading unit coefficient.
    }
    return mRow[mK];
  }
}
