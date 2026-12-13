package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A403551
 * @author Gregory Morse
 */
public class A403551 extends RootSequence {

  /** Construct the sequence. */
  public A403551() {
    super(0, new LambdaSequence(1, k -> Binomial.binomial(2 * k, k).pow(4)), 1, 2);
  }
}
