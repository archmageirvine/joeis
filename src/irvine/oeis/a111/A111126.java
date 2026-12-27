package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A111126 Triangle read by rows: T(k,s) = binomial(k+s,2s+1)*(2k-1)*(2k+1)/(2s+3), k &gt;= 1, 0 &lt;= s &lt;= k-1.
 * @author Gregory Morse
 */
public class A111126 extends LambdaTriangle {

  /** Construct the sequence. */
  public A111126() {
    super(1, 1, 0, (n, k) -> Functions.BINOMIAL.z(n + k, 2 * k + 1)
      .multiply(2L * n - 1).multiply(2L * n + 1).divide(2L * k + 3));
  }
}
