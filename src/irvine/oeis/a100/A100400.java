package irvine.oeis.a100;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A100400 Triangle read by rows: T(n,k) is the number of nonroot nodes of outdegree k (0&lt;=k&lt;=n-1) in all non-crossing trees with n edges.
 * @author Gregory Morse
 */
public class A100400 extends LambdaTriangle {

  /** Construct the sequence. */
  public A100400() {
    super(1, 1, 0, (n, k) -> Binomial.binomial(3L * n - k - 2, 2L * n - 1).multiply(k + 1));
  }
}
