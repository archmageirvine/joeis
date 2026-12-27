package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A403544 Triangle read by rows: T(n,k) = Sum_{j=0..min(k,n-k)} binomial(n,j), 0 &lt;= k &lt;= n; row sums give A323988.
 * @author Gregory Morse
 */
public class A403544 extends LambdaTriangle {

  /** Construct the sequence. */
  public A403544() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, Math.min(k, n - k), j -> Functions.BINOMIAL.z(n, j)));
  }
}
