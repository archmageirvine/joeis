package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341335 For any number n with binary expansion (b_1, ..., b_k), the binary expansion of a(n), say (c_1, ..., c_k) satisfies c_m = Sum_{d | m} b_d mod 2 for m = 1..k.
 * @author Gregory Morse
 */
public class A341335 extends LambdaSequence {

  /** Construct the sequence. */
  public A341335() {
    super(0, n -> {
      final int len = Long.SIZE - Long.numberOfLeadingZeros(n);
      long res = 0;
      for (int d = 1; d <= len; ++d) {
        if ((n & (1L << (len - d))) != 0) {
          for (int k = d; k <= len; k += d) {
            res ^= 1L << (len - k);
          }
        }
      }
      return Z.valueOf(res);
    });
  }
}
