package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A102371 Numbers missing from A102370.
 * @author Gregory Morse
 */
public class A102371 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    mA = mA.xor(mA.add(++mN));
    return mA;
  }
}
