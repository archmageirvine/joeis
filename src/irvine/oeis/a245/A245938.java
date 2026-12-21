package irvine.oeis.a245;

import irvine.oeis.a010.A010060;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245938 Limit-reverse of the Thue-Morse sequence (A010060), with first term as initial block.
 * @author Gregory Morse
 */
public class A245938 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245938() {
    super(0, new A010060(), 0, 1, true, false);
  }
}
