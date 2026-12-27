package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A245243 Triangle, read by rows, defined by T(n,k) = C(n^2 - k^2, n*k - k^2), for k=0..n, n&gt;=0.
 * @author Gregory Morse
 */
public class A245243 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A245243() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).square().subtract(Z.valueOf(k).square()), Z.valueOf(n).multiply(k)
        .subtract(Z.valueOf(k).square())));
  }
}
