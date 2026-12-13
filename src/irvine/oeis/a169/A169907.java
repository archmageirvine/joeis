package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A169907 Carryless product 2*A169887(n).
 * @author Gregory Morse
 */
public class A169907 extends Sequence1 {

  private final A169887 mPrimes = new A169887();

  @Override
  public Z next() {
    return CarrylessDigitArithmetic.multiply(10, mPrimes.next(), 2);
  }
}
