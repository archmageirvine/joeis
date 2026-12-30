package irvine.oeis.a151;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A151683 Irregular triangle read by rows: row n (n&gt;=0) gives binomial(wt(n+k),k), k &gt;= 0, up to the point where the terms are all zeros (wt() = A000120()).
 * @author Gregory Morse
 */
public class A151683 extends Sequence0 {

  private long mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    // The weight increases by at most one, so a zero ends the row.
    if (Long.bitCount(mN + mK) < mK) {
      ++mN;
      mK = 0;
    }
    return Binomial.binomial(Long.bitCount(mN + mK), mK++);
  }
}
