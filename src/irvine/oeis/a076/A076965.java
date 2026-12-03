package irvine.oeis.a076;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A076965 a(1) = 2; thereafter a(n) is the smallest number coprime to a(n-1) and having a(n-1) divisors.
 * @author Gregory Morse
 */
public class A076965 extends Sequence1 {

  private Z mA = null;

  @Override
  public Z next() {
    mA = mA == null ? Z.TWO : DivisorCountMinimum.compute(mA, 2, Integer.MAX_VALUE, p -> mA.mod(p) != 0).value();
    return mA;
  }
}
