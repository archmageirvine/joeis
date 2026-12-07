package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A265334 Numbers that are &gt;= k! but &lt; 2*k! for some k; numbers whose factorial base representation (A007623) begins with digit "1".
 * @author Gregory Morse
 */
public class A265334 extends Sequence1 {

  private long mK = 1;
  private Z mFactorial = Z.ONE;
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.equals(mFactorial.multiply2())) {
      mFactorial = mFactorial.multiply(++mK);
      mN = mFactorial;
    }
    return mN;
  }
}
