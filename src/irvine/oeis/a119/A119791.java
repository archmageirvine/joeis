package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A119791 a(1) = 1, a(n) = number of divisors of n*a(n-1).
 * @author Gregory Morse
 */
public class A119791 extends Sequence1 {

  private Z mN = Z.ZERO;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    mA = Functions.SIGMA0.z(mA.multiply(mN));
    return mA;
  }
}
