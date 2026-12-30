package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371959 For any positive integer n with binary expansion (b_1, ..., b_w) (where b_1 = 1), the binary expansion of a(n) is (c_1, ..., c_w) with c_k = (Sum_{i = 1..ceiling(k/2)} b_i * b_{k + 1 - i}) mod 2 for any k = 1..w; a(0) = 0.
 * @author Gregory Morse
 */
public class A371959 extends LambdaSequence {

  /** Construct the sequence. */
  public A371959() {
    super(0, m -> {
      final Z n = Z.valueOf(m);
      final int w = n.bitLength();
      Z result = Z.ZERO;
      for (int k = 0; k < w; ++k) {
        for (int i = 0; 2 * i <= k; ++i) {
          if (n.testBit(w - 1 - i) && n.testBit(w - 1 - k + i)) {
            result = result.flipBit(w - 1 - k);
          }
        }
      }
      return result;
    });
  }
}
