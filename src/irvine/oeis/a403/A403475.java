package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403475 Expansion of (Sum_{k&gt;=0} binomial(2*k,k)^4 * x^k)^(1/8).
 * @author Gregory Morse
 */
public class A403475 extends RootSequence {

  /** Construct the sequence. */
  public A403475() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(2 * k, k).pow(4)), 1, 8);
  }
}
