package irvine.oeis.a246;

import java.math.BigInteger;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A246564 The n-th least-significant decimal digit of n^^n (in _Don Knuth_'s up-arrow notation).
 * @author Gregory Morse
 */
public class A246564 extends Sequence1 {

  private int mN = 0;

  // Small exponents in the decimal lifting loop.
  private static BigInteger power(final BigInteger b, final int n, final BigInteger mod) {
    if (n <= 1) {
      return n == 0 ? BigInteger.ONE : b;
    }
    final BigInteger v = power(b, n / 2, mod);
    final BigInteger square = v.multiply(v).mod(mod);
    return (n & 1) == 0 ? square : square.multiply(b).mod(mod);
  }

  /**
   * Last digits of b^^b.
   * @param b positive base and height
   * @param digits number of digits (at most b)
   * @return tower residue
   */
  public static Z residue(final Z b, final int digits) {
    final BigInteger mod = BigInteger.TEN.pow(digits);
    if (b.compareTo(Z.THREE) < 0) {
      return b.pow(b.intValueExact()).mod(Z.valueOf(mod));
    }
    if (b.mod(10) == 0) {
      return Z.ZERO;
    }
    // T(3) modulo 1000. From height h >= 3, T(h) and T(h+1)
    // agree in at least h-2 digits by the periods modulo 2^k and 5^k.
    BigInteger t = b.modPow(b.modPow(b, Z.valueOf(100)).add(100), Z.valueOf(1000)).bigIntegerValue();
    // Keep b^(fixed suffix) and b^(10^j) to lift one digit at a time.
    // If p = 2 or 5 divides b, the h-digit exponent suffix is a nonzero
    // multiple of p^h, so it still gives zero modulo p^(h+1).
    BigInteger v = BigInteger.ONE;
    BigInteger u = b.bigIntegerValue().mod(mod);
    BigInteger place = BigInteger.ONE;
    final int height = b.min(Z.valueOf(digits + 2)).intValueExact();
    for (int h = 3; h < height; ++h) {
      // Commit one stable digit, then use the two unsettled digits for this height only.
      v = v.multiply(power(u, t.divide(place).mod(BigInteger.TEN).intValue(), mod)).mod(mod);
      u = power(u, 10, mod);
      place = place.multiply(BigInteger.TEN);
      t = v.multiply(power(u, t.divide(place).mod(BigInteger.valueOf(100)).intValue(), mod)).mod(mod);
    }
    return Z.valueOf(t.mod(mod));
  }

  @Override
  public Z next() {
    ++mN;
    return residue(Z.valueOf(mN), mN).divide(Z.TEN.pow(mN - 1));
  }
}
