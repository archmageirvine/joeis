package irvine.oeis.a134;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A134484 Triangle, read by rows, where T(n,k) = 2^[n*(n-1) - k*(k-1)] * binomial(n,k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A134484 extends LambdaTriangle {

  /** Construct the sequence. */
  public A134484() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(ScaledToeplitzTriangle.element(n, k, 0, 4)));
  }
}
