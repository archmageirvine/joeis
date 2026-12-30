package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a076.A076259;

/**
 * A376305 Run-compression of the sequence of first differences of squarefree numbers.
 * @author Gregory Morse
 */
public class A376305 extends A076259 {

  private Z mLast = null;

  @Override
  public Z next() {
    Z gap;
    do {
      gap = super.next();
    } while (gap.equals(mLast));
    mLast = gap;
    return gap;
  }
}
