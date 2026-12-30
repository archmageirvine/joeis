package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A395972 Triangle read by rows: T(n, k) = 2^n * [x^k] hypergeom([-n, -n, 1], [1], x).
 * @author Gregory Morse
 */
public class A395972 extends LambdaTriangle {

  /** Construct the sequence. */
  public A395972() {
    super(0, (n, k) -> Binomial.binomial(n, k).square().multiply(Functions.FACTORIAL.z(k)).shiftLeft(n));
  }
}
