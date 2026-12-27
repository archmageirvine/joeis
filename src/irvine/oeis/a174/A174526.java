package irvine.oeis.a174;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174526 Triangle t(n,m) = 2*A022166(n,m)-binomial(n,m), read by rows, 0&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A174526 extends LambdaTriangle {
  /** Construct the sequence. */
  public A174526() {
    super(0, (n, k) -> Binomial.gaussianBinomial(n, k, 2).multiply2().subtract(Binomial.binomial(n, k)));
  }
}
