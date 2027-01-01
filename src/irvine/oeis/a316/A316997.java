package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316997 Number of 1's in the first n digits of the binary expansion of sqrt(n).
 * @author Gregory Morse
 */
public class A316997 extends LambdaSequence {

  /** Construct the sequence. */
  public A316997() {
    super(0, n -> {
      final long shift = n - (Long.SIZE - Long.numberOfLeadingZeros(n) + 1) / 2;
      return Z.valueOf(Z.valueOf(n).shiftLeft(2 * shift).sqrt().bitCount());
    });
  }
}
