package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371974 For any positive integer n with binary expansion (b_1, ..., b_w) (where b_1 = 1), the binary expansion of a(n) is (c_1, ..., c_w) with c_k = (Sum_{i = 1 mod (w+1-k)} b_i) mod 2 for k = 1..w; a(0) = 0.
 * @author Gregory Morse
 */
public class A371974 extends LambdaSequence {

  /** Construct the sequence. */
  public A371974() {
    super(0, m -> {
      final Z n = Z.valueOf(m);
      final int w = n.bitLength();
      Z result = Z.ZERO;
      for (int k = 1; k <= w; ++k) {
        for (int i = w - 1; i >= 0; i -= k) {
          if (n.testBit(i)) {
            result = result.flipBit(k - 1);
          }
        }
      }
      return result;
    });
  }
}
