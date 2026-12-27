package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.a331.A331762;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332350 Triangle read by rows: T(m,n) = Sum_{-m&lt;i&lt;m, -n&lt;j&lt;n, gcd{i,j}=1} (m-|i|)*(n-|j|), m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A332350 extends LambdaTriangle {

  /** Construct the sequence. */
  public A332350() {
    super(1, 1, 1, (n, k) -> A331762.weighted(n - 1, k - 1, 1).multiply(4).add(Z.valueOf(n).multiply(k).multiply(4).subtract(2L * n + 2L * k)));
  }
}
