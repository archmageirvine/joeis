package irvine.oeis.a254;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A254632 Triangle read by rows, T(n, k) = 4^n*[x^k]hypergeometric([3/2, -n], [3], -x), n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A254632 extends LambdaTriangle {

  /** Construct the sequence. */
  public A254632() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Functions.CATALAN.z(k + 1)).shiftLeft(2L * (n - k)));
  }
}
