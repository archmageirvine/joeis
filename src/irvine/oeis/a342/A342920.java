package irvine.oeis.a342;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a108.A108951;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342920 a(n) = A342002(A108951(n)).
 * @author Gregory Morse
 */
public class A342920 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342920() {
    super(1, new A108951(), A342920::reducedDerivative);
  }

  private static Z reducedDerivative(Z n) {
    // The primorial digits are the exponents e_p of the represented integer.
    // Its reduced derivative is sum(e_p * rad/p) over the positive digits.
    final Fast primes = new Fast();
    Z rad = Z.ONE;
    Z sum = Z.ZERO;
    for (Z p = Z.TWO; !n.isZero(); p = primes.nextPrime(p)) {
      final Z[] qr = n.divideAndRemainder(p);
      if (!qr[1].isZero()) {
        sum = sum.multiply(p).add(rad.multiply(qr[1]));
        rad = rad.multiply(p);
      }
      n = qr[0];
    }
    return sum;
  }
}
