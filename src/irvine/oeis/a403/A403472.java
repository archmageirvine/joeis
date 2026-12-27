package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403472 Expansion of (Sum_{k&gt;=0} binomial(3*k,k)^2 * x^k)^(1/3).
 * @author Gregory Morse
 */
public class A403472 extends RootSequence {

  /** Construct the sequence. */
  public A403472() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(3 * k, k).square()), 1, 3);
  }
}
