package irvine.oeis.a380;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380600 Irregular table T(n, k), n &gt; 0, k = 1..A000005(n) read by rows: the n-th row lists the numbers of the form n * (d-1) / d with d a positive divisor of n.
 * @author Gregory Morse
 */
public class A380600 extends Sequence1 {

  private long mN = 0;
  private Z[] mD = {};
  private int mK = 0;

  protected Z term(final Z n, final Z d) {
    return n.subtract(n.divide(d));
  }

  @Override
  public Z next() {
    if (mK == mD.length) {
      mD = Jaguar.factor(++mN).divisorsSorted();
      mK = 0;
    }
    return term(Z.valueOf(mN), mD[mK++]);
  }
}
