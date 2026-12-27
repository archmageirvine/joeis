package irvine.oeis.a210;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A210310 G.f.: [ Sum_{n&gt;=0} (n+1)*(n+2)/2 * 4^(n^2) * x^n ]^(1/3).
 * @author Gregory Morse
 */
public class A210310 extends RootSequence {

  /** Construct the sequence. */
  public A210310() {
    super(0, new LambdaSequence(1, n -> Binomial.binomial(n + 2, 2).shiftLeft(2L * n * n)), 1, 3);
  }
}
