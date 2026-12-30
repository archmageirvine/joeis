package irvine.oeis.a378;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378118 a(n) is the multinomial coefficient given by the previous terms, i.e., a(n) = (a(1)+...+a(n-1))!/(a(1)!*...*a(n-1)!).
 * @author Gregory Morse
 */
public class A378118 extends Sequence1 {

  private Z mSum = Z.ZERO;
  private Z mA = null;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.ONE;
    } else {
      final Z sum = mSum.add(mA);
      mA = mA.multiply(Binomial.binomial(sum, mSum));
      mSum = sum;
    }
    return mA;
  }
}
