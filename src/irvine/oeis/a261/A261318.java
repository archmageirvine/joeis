package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A261318 Number of set partitions T'_t(n) of {1,2,...,t} into exactly n parts, with an even number of elements in each part distinguished by marks, and such that no part contains both 1 and t with 1 unmarked or both i and i+1 with i+1 unmarked for some i with 1 &lt;= i &lt; t; triangle T'_t(n), t&gt;=0, 0&lt;=n&lt;=t, read by rows.
 * @author Gregory Morse
 */
public class A261318 extends Triangle {

  /** Construct the sequence. */
  public A261318() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ZERO;
    }
    if (k == 1) {
      return (n & 1) == 0 ? Z.ONE : Z.ZERO;
    }
    Z result = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(k, j).multiply(Z.valueOf(2L * j - 1).pow(n));
      result = result.signedAdd(((k - j) & 1) == 0, term);
    }
    return result.divide(Functions.FACTORIAL.z(k).shiftLeft(k));
  }
}
