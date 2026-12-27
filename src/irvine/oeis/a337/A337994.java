package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A337994 T(n, k) = (k*(2*k+2)*(2*k+1)*(2*n-1)*binomial(2*(n-1),n-1))/(n*(n+1)*(n+2)) for n, k &gt; 0 and T(0, 0) = 1. Triangle read by rows, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A337994 extends LambdaTriangle {

  /** Construct the sequence. */
  public A337994() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Functions.CATALAN.z(n - 1).multiply(k).multiply(2L * n - 1)
      .multiply(Functions.TRIANGULAR.z(2L * k + 1)).divide(Functions.TRIANGULAR.z(n + 1)));
  }
}
