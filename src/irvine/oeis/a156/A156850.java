package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A156850 a(1)=2, a(n+1) is the smallest prime &gt; (a(n) + sum of digits of a(n)).
 * @author Gregory Morse
 */
public class A156850 extends Sequence1 {

  private Z mA = Z.TWO;

  @Override
  public Z next() {
    final Z res = mA;
    mA = Functions.NEXT_PRIME.z(res.add(Functions.DIGIT_SUM.z(res)));
    return res;
  }
}
