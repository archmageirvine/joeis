package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403547 Expansion of (Sum_{k&gt;=0} binomial(2*k,k)^7 * x^k)^(1/2).
 * @author Gregory Morse
 */
public class A403547 extends RootSequence {

  /** Construct the sequence. */
  public A403547() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(2 * k, k).pow(7)), 1, 2);
  }
}
