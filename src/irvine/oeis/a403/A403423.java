package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403423 Expansion of (Sum_{k&gt;=0} binomial(8*k,k) * x^k)^(1/4).
 * @author Gregory Morse
 */
public class A403423 extends RootSequence {

  /** Construct the sequence. */
  public A403423() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(8 * k, k)), 1, 4);
  }
}
