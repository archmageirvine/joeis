package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A371631 Primes whose product of nonzero digits divided by the sum of its digits is also prime.
 * @author Gregory Morse
 */
public class A371631 extends FilterSequence {

  /** Construct the sequence. */
  public A371631() {
    super(1, new A000040(), n -> {
      final Z[] qr = Functions.DIGIT_NZ_PRODUCT.z(n).divideAndRemainder(Functions.DIGIT_SUM.z(n));
      return qr[1].isZero() && qr[0].isProbablePrime();
    });
  }
}
