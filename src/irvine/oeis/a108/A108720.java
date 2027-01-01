package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A108720 a(n)=a(n-1)+sum of digits(a(n-1))*sum of digits(a(n-2)).
 * @author Gregory Morse
 */
public class A108720 extends Sequence1 {

  private Z mA = Z.ONE;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    final Z res = mA;
    mA = mB;
    mB = mB.add(Functions.DIGIT_SUM.z(res).multiply(Functions.DIGIT_SUM.z(mA)));
    return res;
  }
}
