package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A131120 a(1)=1. a(n+1) = n!/lcm(a(1),a(2),...,a(n)).
 * @author Gregory Morse
 */
public class A131120 extends Sequence1 {

  private long mN = 0;
  private Z mLcm = Z.ONE;

  @Override
  public Z next() {
    final Z res = Functions.FACTORIAL.z(mN++).divide(mLcm);
    mLcm = Functions.LCM.z(mLcm, res);
    return res;
  }
}
