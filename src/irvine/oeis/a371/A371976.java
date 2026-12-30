package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371976 For any nonnegative integer n with binary expansion Sum_{i &gt;= 0} b_i * 2^i, the binary expansion of a(n) is Sum_{i &gt;= 0} c_i * 2^i with c_i = (Sum_{k &gt; 0} b_{k*(i+1)-1}) mod 2 for any i &gt;= 0.
 * @author Gregory Morse
 */
public class A371976 extends LambdaSequence {

  /** Construct the sequence. */
  public A371976() {
    super(0, m -> {
      final Z n = Z.valueOf(m);
      final int w = n.bitLength();
      Z result = Z.ZERO;
      for (int k = 1; k <= w; ++k) {
        for (int i = k - 1; i < w; i += k) {
          if (n.testBit(i)) {
            result = result.flipBit(k - 1);
          }
        }
      }
      return result;
    });
  }
}
