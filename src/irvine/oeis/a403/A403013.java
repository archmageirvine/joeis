package irvine.oeis.a403;

import irvine.oeis.FiniteSequence;

/**
 * A403013 Numbers k such that lambda_k == -(a - 1 + a^(-1)) (mod a^2 + a^(-2)), where Sum_{k&gt;=0} lambda_k*q^k = Product_{j&gt;=1} (1 - q^j)/((1 - a*q^j)*(1 - q^j/a)) is the crank generating function.
 * @author Sean A. Irvine
 */
public class A403013 extends FiniteSequence {

  /** Construct the sequence. */
  public A403013() {
    super(1, FINITE, 3, 5, 13, 29, 35, 37, 43, 51, 53, 61, 67, 69, 77, 83, 85, 91, 93, 99, 107, 115, 123, 139, 155);
  }
}
