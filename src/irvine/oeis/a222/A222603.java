package irvine.oeis.a222;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A222603 a(1)=1; for n&gt;0, a(n+1) is the least practical number q&gt;a(n) such that 2(a(n)+1)-q is practical.
 * @author Gregory Morse
 */
public class A222603 extends Sequence1 {

  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    final Z sum = mA.add(1).multiply2();
    do {
      mA = mA.add(1);
    } while (!Predicates.PRACTICAL.is(mA) || !Predicates.PRACTICAL.is(sum.subtract(mA)));
    return mA;
  }
}
