package irvine.oeis.a334;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A334703 Triangle read by rows: T(n,k) = binomial(n*k,3) (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A334703 extends LambdaTriangle {

  /** Construct the sequence. */
  public A334703() {
    super(0, (n, k) -> Binomial.binomial((long) n * k, 3));
  }
}
