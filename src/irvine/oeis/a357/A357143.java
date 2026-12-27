package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A357143 a(n) is sum of the base-5 digits of n each raised to the number of digits of n in base 5.
 * @author Gregory Morse
 */
public class A357143 extends Sequence1 implements DirectSequence {

  private long mN = 0;

  @Override
  public Z a(final Z n) {
    final String s = n.toString(5);
    Z sum = Z.ZERO;
    for (int k = 0; k < s.length(); ++k) {
      sum = sum.add(Z.valueOf(s.charAt(k) - '0').pow(s.length()));
    }
    return sum;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
