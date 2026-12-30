package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A395930 Triangle read by rows: T(n, k) = 4^n * [x^k] hypergeom([-n, -n, 1/2], [1], x).
 * @author Gregory Morse
 */
public class A395930 extends LambdaTriangle {

  /** Construct the sequence. */
  public A395930() {
    super(0, (n, k) -> Binomial.binomial(n, k).square().multiply(Functions.FACTORIAL.z(k))
      .multiply(Binomial.binomial(2L * k, k)).shiftLeft(2L * (n - k)));
  }
}
