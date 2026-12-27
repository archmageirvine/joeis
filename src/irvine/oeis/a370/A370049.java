package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A370049 Square array A(n, k), n, k &gt;= 0, read by antidiagonals; for any n and k &gt;= 0 with respective binary expansions Sum_{i &gt; 0} b_i*2^(i-1) and Sum_{i &gt; 0} c_i*2^(i-1), the binary expansion of A(n, k) is Sum_{i &gt; 0} d_i*2^(i-1) with d_i = (Sum_{k divides i} b_k*c_{i/k}) mod 2 for any i &gt; 0.
 * @author Gregory Morse
 */
public class A370049 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    Z res = Z.ZERO;
    for (int x = n - k; x != 0; x &= x - 1) {
      final int i = Integer.numberOfTrailingZeros(x) + 1;
      for (int y = k; y != 0; y &= y - 1) {
        res = res.flipBit(i * (Integer.numberOfTrailingZeros(y) + 1) - 1);
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A370049() {
    super(0L);
  }
}
