package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A395418 For any n with Hamming weight h &gt; 0, reverse each chunk of h bits in the binary expansion of n (possibly with leading 0's); a(0) = 0.
 * @author Gregory Morse
 */
public class A395418 extends LambdaSequence {

  /** Construct the sequence. */
  public A395418() {
    super(0, n -> {
      final int h = Long.bitCount(n);
      Z res = Z.ZERO;
      for (int k = 0; k < Long.SIZE - Long.numberOfLeadingZeros(n); ++k) {
        if ((n & (1L << k)) != 0) {
          res = res.setBit((k / h + 1) * h - 1 - k % h);
        }
      }
      return res;
    });
  }
}
