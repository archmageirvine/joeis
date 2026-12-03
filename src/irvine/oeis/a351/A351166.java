package irvine.oeis.a351;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A351166 a(1)=1; for n &gt; 1, a(n) is the smallest number that has n divisors and is coprime to a(n-1).
 * @author Gregory Morse
 */
public class A351166 extends Sequence1 {

  private Z mN = Z.ZERO;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    mA = DivisorCountMinimum.compute(mN, 2, Integer.MAX_VALUE, p -> mA.mod(p) != 0).value();
    return mA;
  }
}
