package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403549 Expansion of (Sum_{k&gt;=0} binomial(2*k,k)^9 * x^k)^(1/2).
 * @author Gregory Morse
 */
public class A403549 extends RootSequence {

  /** Construct the sequence. */
  public A403549() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(2 * k, k).pow(9)), 1, 2);
  }
}
