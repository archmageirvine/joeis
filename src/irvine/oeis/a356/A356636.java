package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A356636 Triangle read by rows. T(n, k) = binomial(n, k) * n!^2 / floor(n/2)!^2.
 * @author Gregory Morse
 */
public class A356636 extends LambdaTriangle {

  /** Construct the sequence. */
  public A356636() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Functions.FALLING_FACTORIAL.z(n, n - n / 2).square()));
  }
}
