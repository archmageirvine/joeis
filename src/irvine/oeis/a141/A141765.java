package irvine.oeis.a141;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A141765 Triangle T, read by rows, such that row n equals column 0 of matrix power M^n where M is a triangular matrix defined by M(k+m,k) = binomial(k+m,k) for m=0..2 and zeros elsewhere. Width-2-restricted finite functions.
 * @author Gregory Morse
 */
public class A141765 extends Sequence0 {

  private Z[] mRow = {Z.ONE};
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final Z[] row = new Z[mRow.length + 2];
      Arrays.fill(row, Z.ZERO);
      for (int k = 0; k < mRow.length; ++k) {
        row[k] = row[k].add(mRow[k]);
        row[k + 1] = row[k + 1].add(mRow[k].multiply(k + 1));
        row[k + 2] = row[k + 2].add(mRow[k].multiply(Binomial.binomial(k + 2, 2)));
      }
      mRow = row;
      mK = 0;
    }
    return mRow[mK++];
  }
}
