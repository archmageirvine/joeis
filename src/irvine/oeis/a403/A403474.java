package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403474 Expansion of (Sum_{k&gt;=0} binomial(5*k,k)^2 * x^k)^(1/5).
 * @author Gregory Morse
 */
public class A403474 extends RootSequence {

  /** Construct the sequence. */
  public A403474() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(5 * k, k).square()), 1, 5);
  }
}
