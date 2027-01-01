package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117061 a(n) = (s(n-1))^2+n, with a(1) = 1 and s(k) = A007953(a(k)).
 * @author Gregory Morse
 */
public class A117061 extends Sequence1 {

  private Z mA = Z.ZERO;
  private long mN = 0;

  @Override
  public Z next() {
    mA = Functions.DIGIT_SUM.z(mA).square().add(++mN);
    return mA;
  }
}
