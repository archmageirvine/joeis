package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A391588 a(n) = A003817(n) XOR (A003817(n)*n).
 * @author Gregory Morse
 */
public class A391588 extends LambdaSequence {

  static Z ones(final long n) {
    return Z.ONE.shiftLeft(Long.SIZE - Long.numberOfLeadingZeros(n)).subtract(1);
  }

  /** Construct the sequence. */
  public A391588() {
    super(1, n -> ones(n).xor(ones(n).multiply(n)));
  }
}
