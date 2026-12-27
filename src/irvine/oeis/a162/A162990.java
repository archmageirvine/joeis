package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A162990 Triangle of polynomial coefficients related to 3F2([1,n+1,n+1],[n+2,n+2],z).
 * @author Gregory Morse
 */
public class A162990 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A162990() {
    super(1, 1, 1, (n, m) -> new Q(Functions.FACTORIAL.z(Z.valueOf(n).add(1)), m).square().toZ());
  }
}
