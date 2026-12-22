package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A264774 Triangle T(n,k) = binomial(5*n - 4*k, 4*n - 3*k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A264774 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A264774() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.FIVE.multiply(n).subtract(Z.FOUR.multiply(k)), Z.FOUR.multiply(n)
        .subtract(Z.THREE.multiply(k))));
  }
}
