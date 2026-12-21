package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141692 Triangle read by rows: T(n,k) = n*(binomial(n - 1, k - 1) - binomial(n - 1, k)), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A141692 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141692() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))
        .subtract(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k))).multiply(n));
  }
}
