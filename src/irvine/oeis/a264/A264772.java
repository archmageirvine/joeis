package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A264772 Triangle T(n,k) = binomial(3*n - 2*k, 2*n - k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A264772 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A264772() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.THREE.multiply(n).subtract(Z.TWO.multiply(k)), Z.valueOf(n).subtract(k)));
  }
}
