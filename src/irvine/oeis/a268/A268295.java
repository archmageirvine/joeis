package irvine.oeis.a268;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A268295 Terms at square positions in Pascal's triangle when in flattened form.
 * @author Gregory Morse
 */
public class A268295 extends Sequence0 {

  private long mN = -1;
  private long mRow;

  @Override
  public Z next() {
    final long pos = ++mN * mN;
    while ((mRow + 1) * (mRow + 2) / 2 <= pos) {
      ++mRow;
    }
    return Binomial.binomial(mRow, pos - mRow * (mRow + 1) / 2);
  }
}
