package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403548 Expansion of (Sum_{k&gt;=0} binomial(2*k,k)^8 * x^k)^(1/2).
 * @author Gregory Morse
 */
public class A403548 extends RootSequence {

  /** Construct the sequence. */
  public A403548() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(2 * k, k).pow(8)), 1, 2);
  }
}
