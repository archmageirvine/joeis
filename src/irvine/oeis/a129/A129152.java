package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A129152 The n-th arithmetic derivative of 5^6.
 * @author Gregory Morse
 */
public class A129152 extends Sequence0 {

  private Z mA = Z.FIVE.pow(6);

  @Override
  public Z next() {
    final Z result = mA;
    mA = Functions.ARD.z(mA);
    return result;
  }
}
