package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A342311 T(n, k) = (n - k + 2)*binomial(2*n, n + k - 2). Triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A342311 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A342311() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).subtract(k).add(2).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n)
        .add(k).subtract(2))));
  }
}
