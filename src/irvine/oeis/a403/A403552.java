package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403552 Expansion of (Sum_{k&gt;=0} binomial(2*k,k)^4 * x^k)^(1/4).
 * @author Gregory Morse
 */
public class A403552 extends RootSequence {

  /** Construct the sequence. */
  public A403552() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(2 * k, k).pow(4)), 1, 4);
  }
}
