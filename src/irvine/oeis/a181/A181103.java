package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A181103 a(n) is the least prime greater than a(n-1) such that abs(a(n-2) + a(n-1) - a(n)) is prime; a(1)=2, a(2)=3.
 * @author Gregory Morse
 */
public class A181103 extends Sequence1 {

  private Z mA = Z.TWO;
  private Z mB = Z.THREE;

  @Override
  public Z next() {
    final Z res = mA;
    final Z sum = mA.add(mB);
    mA = mB;
    do {
      mB = Functions.NEXT_PRIME.z(mB);
    } while (!sum.subtract(mB).abs().isProbablePrime());
    return res;
  }
}
