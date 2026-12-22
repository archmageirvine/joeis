package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A177229 Triangle, read by rows, T(n, k) = -binomial(n,k) for 1 &lt;= k &lt;= n-1, otherwise T(n, k) = 4.
 * @author Gregory Morse
 */
public class A177229 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A177229() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.FOUR : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).negate());
  }
}
