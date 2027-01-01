package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.a003.A003586;

/**
 * A096075 Least common multiple of first n 3-smooth numbers.
 * @author Gregory Morse
 */
public class A096075 extends A003586 {

  private Z mLcm = Z.ONE;

  @Override
  public Z next() {
    mLcm = mLcm.lcm(super.next());
    return mLcm;
  }
}
