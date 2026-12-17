package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403546 Expansion of (Sum_{k&gt;=0} binomial(2*k,k)^6 * x^k)^(1/2).
 * @author Gregory Morse
 */
public class A403546 extends RootSequence {

  /** Construct the sequence. */
  public A403546() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(2 * k, k).pow(6)), 1, 2);
  }
}
