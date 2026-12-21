package irvine.oeis.a246;

import irvine.oeis.a010.A010060;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A246147 Index sequence for limit-block extending A010060 (Thue-Morse sequence) with first term as initial block.
 * @author Gregory Morse
 */
public class A246147 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A246147() {
    super(0, new A010060(), 0, 1, false, true);
  }
}
