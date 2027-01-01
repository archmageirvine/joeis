package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A193181 a(n) = lcm(f(1),f(2),...,f(n)) with f(x) = x^2+1.
 * @author Gregory Morse
 */
public class A193181 extends Sequence1 {

  private long mN = 0;
  private Z mLcm = Z.ONE;

  @Override
  public Z next() {
    mLcm = Functions.LCM.z(mLcm, Z.valueOf(++mN).square().add(1));
    return mLcm;
  }
}
