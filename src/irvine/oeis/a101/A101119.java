package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A101119 Nonzero differences of A006519 (highest power of 2 dividing n) and A003484 (Radon function).
 * @author Gregory Morse
 */
public class A101119 extends LambdaSequence {

  /** Construct the sequence. */
  public A101119() {
    super(1, n -> {
      final long e = 4L + Long.numberOfTrailingZeros(n);
      return Z.ONE.shiftLeft(e).subtract(Z.ONE.shiftLeft(e & 3)).subtract(2 * (e & ~3L));
    });
  }
}
