package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A276350 Sum of digits of 1/n in factorial base.
 * @author Gregory Morse
 */
public class A276350 extends LambdaSequence {

  /** Construct the sequence. */
  public A276350() {
    super(1, n -> entry(n));
  }

  private static Z entry(final long n) {

    long value = 1 % n;
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (long r = 2; value != 0; ++r) {
      final Z[] qr = Z.valueOf(value).multiply(r).divideAndRemainder(Z.valueOf(n));
      sum = sum.add(qr[0]);
      value = qr[1].longValueExact();
    }
    return sum;
  }
}
