package irvine.oeis.a246;

import irvine.oeis.a000.A000002;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A246145 Index sequence for limit-block extending A000002 (Kolakoski sequence) with first term as initial block.
 * @author Gregory Morse
 */
public class A246145 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A246145() {
    super(1, new A000002(), 0, 1, false, true);
  }
}
