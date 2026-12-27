package irvine.oeis.a202;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A202942 G.f.: [ Sum_{n&gt;=0} (n+1)*(n+2)/2 * 2^(n^2) * x^n ]^(1/3).
 * @author Gregory Morse
 */
public class A202942 extends RootSequence {

  /** Construct the sequence. */
  public A202942() {
    super(0, new LambdaSequence(1, n -> Binomial.binomial(n + 2, 2).shiftLeft((long) n * n)), 1, 3);
  }
}
