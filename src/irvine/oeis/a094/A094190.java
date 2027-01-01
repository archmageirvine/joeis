package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A094190 Least n-digit automorphic number.
 * @author Gregory Morse
 */
public class A094190 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    final Z f = Z.FIVE.pow(mN);
    final Z x = f.multiply(f.modInverse(Z.ONE.shiftLeft(mN)));
    final Z y = Z.TEN.pow(mN).add(1).subtract(x);
    return x.min(y).compareTo(Z.TEN.pow(mN - 1)) < 0 ? x.max(y) : x.min(y);
  }
}
