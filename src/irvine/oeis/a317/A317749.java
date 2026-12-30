package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A317749 a(n+1) = d(n) + d(a(n)) with a(1)=1, where d(n) is the number of the divisors of n.
 * @author Gregory Morse
 */
public class A317749 extends Sequence1 {

  private Z mN = Z.ZERO;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z res = mA;
    mN = mN.add(1);
    mA = Functions.SIGMA0.z(mN).add(Functions.SIGMA0.z(mA));
    return res;
  }
}
