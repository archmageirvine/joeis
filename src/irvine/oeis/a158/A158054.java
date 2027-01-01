package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A158054 a(1)=2, a(n+1) is the smallest prime &gt; n*(sum of decimal digits of a(n)).
 * @author Gregory Morse
 */
public class A158054 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.TWO;

  @Override
  public Z next() {
    final Z res = mA;
    mA = Functions.NEXT_PRIME.z(Functions.DIGIT_SUM.z(res).multiply(++mN));
    return res;
  }
}
