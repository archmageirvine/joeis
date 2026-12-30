package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A348112 a(n) = t(n)*a(n-1) + a(n-2) for n&gt;1 where t(n) is the Prouhet-Thue-Morse sequence A106400 with a(0)=0 and a(1)=1.
 * @author Gregory Morse
 */
public class A348112 extends Sequence0 {

  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;
  private long mN = 1;

  @Override
  public Z next() {
    final Z res = mA;
    mA = mB;
    mB = Functions.THUE_MORSE.i(++mN) == 0 ? res.add(mB) : res.subtract(mB);
    return res;
  }
}
