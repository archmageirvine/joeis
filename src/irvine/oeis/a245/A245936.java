package irvine.oeis.a245;

import irvine.oeis.a000.A000002;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245936 Limit-reverse of the Kolakoski sequence (A000002), with first term as initial block.
 * @author Gregory Morse
 */
public class A245936 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245936() {
    super(1, new A000002(), 0, 1, true, false);
  }
}
