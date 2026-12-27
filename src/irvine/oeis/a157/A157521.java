package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A157521 Triangle T(n, k) = n! * binomial(n, k)*( psi(n-k+1) - psi(k+1) ), read by rows.
 * @author Gregory Morse
 */
public class A157521 extends LambdaTriangle {

  /** Construct the sequence. */
  public A157521() {
    super(0, (n, k) -> Functions.HARMONIC.q(n - k).subtract(Functions.HARMONIC.q(k)).multiply(Functions.FACTORIAL.z(n)).multiply(Binomial.binomial(n, k)).toZ());
  }
}
