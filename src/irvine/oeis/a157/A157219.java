package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A157219 Triangle T(n, k) = binomial(n*f(n,k), f(n,k)), where f(n, k) = k if k &lt;= floor(n/2) otherwise n-k, read by rows.
 * @author Gregory Morse
 */
public class A157219 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A157219() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(((Z.valueOf(k).compareTo(new Q(n,
        2).floor()) <= 0) ? Z.valueOf(k) : Z.valueOf(n).subtract(k)).multiply(n), (Z.valueOf(k)
        .compareTo(new Q(n, 2).floor()) <= 0) ? Z.valueOf(k) : Z.valueOf(n).subtract(k)));
  }
}
