package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a057.A057820;

/**
 * A376308 Run-compression of the sequence of first differences of prime-powers.
 * @author Gregory Morse
 */
public class A376308 extends A057820 {

  private Z mLast = null;

  /** Construct the sequence. */
  public A376308() {
    super.next();
  }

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
