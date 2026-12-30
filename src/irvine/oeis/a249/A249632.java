package irvine.oeis.a249;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A249632 Triangular array read by rows.  T(n,k) is the number of labeled trees with black and white nodes having exactly k black nodes, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A249632 extends LambdaTriangle {

  /** Construct the sequence. */
  public A249632() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Z.valueOf(n).pow(Math.max(0, n - 2))));
  }
}
