package irvine.oeis.a351;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A351583 Triangle read by rows: T(n,k) = A(k,n-k), 1 &lt;= k &lt; n, 2 &lt;= n, where A(m,n) is the number of distinct strings consisting of one X, 2*m-1 Y's and 2*n-1 Z's in which the X lies to the right of at least m Y's and at least n Z's.
 * @author Gregory Morse
 */
public class A351583 extends LambdaTriangle {

  /** Construct the sequence. */
  public A351583() {
    super(2, 2, 1, (n, k) -> Binomial.binomial(2L * n - 1, 2L * k).multiply(2L * k)
      .subtract(Binomial.binomial(n, k).multiply(Binomial.binomial(n - 1, k)).multiply(k)).divide2());
  }
}
