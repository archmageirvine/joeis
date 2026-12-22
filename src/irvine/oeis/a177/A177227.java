package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A177227 Triangle, read by rows, T(n, k) = -binomial(n,k) for 0 &lt; k &lt; n, otherwise T(n, k) = 2.
 * @author Gregory Morse
 */
public class A177227 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A177227() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.TWO : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).negate());
  }
}
