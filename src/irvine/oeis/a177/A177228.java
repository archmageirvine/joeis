package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A177228 Triangle read by rows: T(n, k) = -binomial(n,k) for 1 &lt;= k &lt;= n-1, otherwise T(n, k) = 3.
 * @author Gregory Morse
 */
public class A177228 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A177228() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.THREE : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).negate());
  }
}
