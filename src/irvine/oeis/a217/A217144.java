package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A217144 Alternating sums of squares of Bell numbers (A000110).
 * @author Gregory Morse
 */
public class A217144 extends Sequence0 {

  private int mN = -1;
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    mA = Functions.BELL.z(++mN).square().subtract(mA);
    return mA;
  }
}
