package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a276.A276076;

/**
 * A376400 a(0) = 1, and for n &gt; 0, a(n) = a(n-1) * A276076(a(n-1)), where A276076 is the factorial base exp-function.
 * @author Gregory Morse
 */
public class A376400 extends Sequence0 {

  private final A276076 mExp = new A276076();
  private Z mA = null;

  @Override
  public Z next() {
    mA = mA == null ? Z.ONE : mA.multiply(mExp.a(mA));
    return mA;
  }
}
