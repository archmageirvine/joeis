package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A022290 Replace 2^k in binary expansion of n with Fibonacci(k+2).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A022290 extends Sequence0 implements DirectSequence {

  /**
   * Return the sum of Fibonacci numbers indicated by the mask.
   * @param m binary mask, with bit k representing Fibonacci(k+2)
   * @return the sum
   */
  public static Z zeckendorf(final Z m) {
    return Zeckendorf.decode(m);
  }

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    return zeckendorf(mN);
  }

  @Override
  public Z a(final Z n) {
    return zeckendorf(n);
  }

  @Override
  public Z a(final long n) {
    return zeckendorf(Z.valueOf(n));
  }
}
