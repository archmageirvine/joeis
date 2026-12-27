package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403473 Expansion of (Sum_{k&gt;=0} binomial(4*k,k)^2 * x^k)^(1/8).
 * @author Gregory Morse
 */
public class A403473 extends RootSequence {

  /** Construct the sequence. */
  public A403473() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(4 * k, k).square()), 1, 8);
  }
}
