package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.a003.A003041;

/**
 * A348240 a(n) = Sum_{k = 0..floor(n/2)} A003041(n-2*k).
 * @author Gregory Morse
 */
public class A348240 extends A003041 {

  private Z mA = Z.ZERO;
  private Z mB = Z.ZERO;

  @Override
  public Z next() {
    final Z t = mA.add(super.next());
    mA = mB;
    mB = t;
    return t;
  }
}
