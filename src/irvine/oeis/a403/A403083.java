package irvine.oeis.a403;

import irvine.oeis.FiniteSequence;

/**
 * A403083 Numbers k such that lambda_k == -1 (mod a - 1 + a^(-1)), where Sum_{k&gt;=0} lambda_k*q^k = Product_{j&gt;=1} (1 - q^j)/((1 - a*q^j)*(1 - q^j/a)) is the crank generating function.
 * @author Sean A. Irvine
 */
public class A403083 extends FiniteSequence {

  /** Construct the sequence. */
  public A403083() {
    super(1, FINITE, 2, 3, 4, 9, 15, 16, 20, 21, 26, 27, 28, 32, 38, 39, 40, 52, 56, 62, 64, 68, 70, 76, 94, 106, 118, 130);
  }
}
