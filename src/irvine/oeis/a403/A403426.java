package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403426 Expansion of (Sum_{k&gt;=0} binomial(25*k,k) * x^k)^(1/5).
 * @author Gregory Morse
 */
public class A403426 extends RootSequence {

  /** Construct the sequence. */
  public A403426() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(25 * k, k)), 1, 5);
  }
}
