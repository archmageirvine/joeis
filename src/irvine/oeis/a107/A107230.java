package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A107230 A number triangle of inverse Chebyshev transforms.
 * @author Gregory Morse
 */
public class A107230 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A107230() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n)
        .subtract(k), new Q(Z.valueOf(n).subtract(k), 2).floor())));
  }
}
