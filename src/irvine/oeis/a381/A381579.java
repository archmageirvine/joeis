package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A381579 The Chung-Graham representation of n: representation of n in base of even-indexed Fibonacci numbers.
 * @author Gregory Morse
 */
public class A381579 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  static Z encode(final Z n) {
    Z code = Z.ZERO;
    Z r = n;
    int k = 2;
    while (Functions.FIBONACCI.z(k).compareTo(n) <= 0) {
      k += 2;
    }
    while ((k -= 2) > 0) {
      final Z[] qr = r.divideAndRemainder(Functions.FIBONACCI.z(k));
      code = code.multiply(10).add(qr[0]);
      r = qr[1];
    }
    return code;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return encode(mN);
  }
}
