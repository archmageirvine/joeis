package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A214800 The n-th arithmetic derivative of 4^5.
 * @author Gregory Morse
 */
public class A214800 extends Sequence0 {

  private Z mA = Z.FOUR.pow(5);

  @Override
  public Z next() {
    final Z result = mA;
    mA = Functions.ARD.z(mA);
    return result;
  }
}
