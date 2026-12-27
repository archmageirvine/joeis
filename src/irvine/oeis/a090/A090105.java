package irvine.oeis.a090;

import java.math.BigInteger;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000142;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090105 Decimal value of largest digit of n! when it was written in base n.
 * @author Gregory Morse
 */
public class A090105 extends SimpleTransformSequence {

  // Split on powers of the base so each half can be examined independently.
  private static long maxDigit(final int base, final BigInteger value, final BigInteger[] powers, final int k) {
    if (value.bitLength() < 64) {
      return Functions.DIGIT_MAX.l(base, value.longValue());
    }
    final BigInteger[] qr = value.divideAndRemainder(powers[k]);
    final long low = maxDigit(base, qr[1], powers, k - 1);
    return low == base - 1 ? low : Math.max(low, maxDigit(base, qr[0], powers, k - 1));
  }

  private static Z maxDigit(final int n, final Z factorial) {
    if (n == 1) {
      return Z.ONE;
    }
    // n! < n^n, so at most n digits are needed.
    final BigInteger[] powers = new BigInteger[Integer.SIZE - Integer.numberOfLeadingZeros(n - 1)];
    powers[0] = BigInteger.valueOf(n);
    for (int k = 1; k < powers.length; ++k) {
      powers[k] = powers[k - 1].multiply(powers[k - 1]);
    }
    return Z.valueOf(maxDigit(n, factorial.bigIntegerValue(), powers, powers.length - 1));
  }

  /** Construct the sequence. */
  public A090105() {
    super(1, new A000142().skip(1), A090105::maxDigit);
  }
}
