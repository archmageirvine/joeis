package irvine.oeis.a375;

import irvine.math.z.Z;

/**
 * A375520 a(n) = A375516(n)/LCM{1,...,n}.
 * @author Gregory Morse
 */
public class A375520 extends A375516 {

  private long mN = 0;
  private Z mLcm = Z.ONE;

  @Override
  public Z next() {
    final Z t = super.next().divide(mLcm);
    mLcm = mLcm.lcm(Z.valueOf(++mN));
    return t;
  }
}
