package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A085610 Least m ending in 1 such that m^n ends in a string of n 0's followed by the final 1.
 * @author Gregory Morse
 */
public class A085610 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    // Lifting the exponent gives m = 1 mod 5^(n+1-v_5(n)). For odd n
    // we also need m = 1 mod 2^(n+1); for even n either sign is allowed
    // modulo 2^(n+1-v_2(n)), since one of m-1 and m+1 has valuation 1.
    int v = 0;
    for (int k = mN; k % 5 == 0; k /= 5) {
      ++v;
    }
    final Z five = Z.FIVE.pow(mN + 1 - v);
    final Z two = Z.ONE.shiftLeft(mN + 1 - Integer.numberOfTrailingZeros(mN));
    // For even n the negative sign gives a smaller positive multiplier.
    final Z t = (mN & 1) == 1 ? two : five.modInverse(two).multiply(-2).mod(two);
    return five.multiply(t).add(1);
  }
}
