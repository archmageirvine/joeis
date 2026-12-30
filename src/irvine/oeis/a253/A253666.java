package irvine.oeis.a253;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A253666 Triangle read by rows, T(n,k) = C(n,k)*n!/(floor(n/2)!)^2, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A253666 extends LambdaTriangle {

  /** Construct the sequence. */
  public A253666() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Binomial.binomial(n, n / 2))
      .multiply((n & 1) == 0 ? 1 : n / 2 + 1));
  }
}
