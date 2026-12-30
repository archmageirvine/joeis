package irvine.oeis.a339;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A339031 T(n, k) = k*P(n, k), where P(n, k) is the number of partitions of an n-set with k blocks, the largest of which has the size n - k + 1. Triangle T(n, k) for 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A339031 extends LambdaTriangle {

  /** Construct the sequence. */
  public A339031() {
    super(0, (n, k) -> {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      return k.equals(n) ? Z.valueOf(n) : Binomial.binomial(n, k - 1).multiply(k);
    });
  }
}
