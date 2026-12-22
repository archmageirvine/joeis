package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A344565 Triangle read by rows, for 0 &lt;= k &lt;= n: T(n, k) = binomial(n, k) * binomial(binomial(n + 3, 2), 2).
 * @author Gregory Morse
 */
public class A344565 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A344565() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(3)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(4), Z.FOUR)));
  }
}
