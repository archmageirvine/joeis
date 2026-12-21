package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A178046 Triangle t(n, m) = 2*binomial(n,m)^2 -A008292(n+1,m+1)^2 read by rows.
 * @author Gregory Morse
 */
public class A178046 extends LambdaTriangle {

  /** Construct the sequence. */
  public A178046() {
    super(0, (n, k) -> Binomial.binomial(n, k).square().multiply2().subtract(Functions.EULERIAN1.z(n + 1, k).square()));
  }
}
