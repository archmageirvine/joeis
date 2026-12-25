package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A328826 Triangle read by rows: binomial(n,k)*(2*n-k)!, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A328826 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A328826() {
    super(0, 0, 0, (n, k) -> Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(2L * n - k)));
  }
}
