package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A133903 a(n) = a(n-1) + A000005(n-1) if a(n-1) is not divisible by 3, otherwise a(n) = a(n-1)/3.
 * @author Gregory Morse
 */
public class A133903 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z res = mA;
    ++mN;
    mA = res.mod(3) == 0 ? res.divide(3) : res.add(Functions.SIGMA0.z(mN));
    return res;
  }
}
