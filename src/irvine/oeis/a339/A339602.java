package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A339602 a(n) = (a(n-2) XOR A030101(a(n-1))) + 1, a(0) = 0, a(1) = 1.
 * @author Gregory Morse
 */
public class A339602 extends Sequence0 {

  private Z mA = null;
  private Z mB = Z.ZERO;

  @Override
  public Z next() {
    final Z res = mB;
    mB = mA == null ? Z.ONE : mA.xor(Functions.REVERSE.z(2, mB)).add(1);
    mA = res;
    return res;
  }
}
