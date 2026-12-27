package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A275535 a(n) = the smallest positive multiple of n that is the sum of more than 1 consecutive positive integers.
 * @author Gregory Morse
 */
public class A275535 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    return mN.bitCount() == 1 ? mN.multiply(3) : mN;
  }
}
