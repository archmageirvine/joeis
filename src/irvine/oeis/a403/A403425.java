package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403425 Expansion of (Sum_{k&gt;=0} binomial(9*k,k) * x^k)^(1/3).
 * @author Gregory Morse
 */
public class A403425 extends RootSequence {

  /** Construct the sequence. */
  public A403425() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(9 * k, k)), 1, 3);
  }
}
