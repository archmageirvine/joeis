package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403424 Expansion of (Sum_{k&gt;=0} binomial(16*k,k) * x^k)^(1/8).
 * @author Gregory Morse
 */
public class A403424 extends RootSequence {

  /** Construct the sequence. */
  public A403424() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(16 * k, k)), 1, 8);
  }
}
