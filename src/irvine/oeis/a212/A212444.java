package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a181.A181935;

/**
 * A212444 Iterates A212439, starting from 0.
 * @author Gregory Morse
 */
public class A212444 extends Sequence0 {

  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    final Z res = mA;
    mA = mA.multiply2().add(A181935.curlingNumber(mA.toString(2)) & 1);
    return res;
  }
}
