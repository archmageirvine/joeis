package irvine.oeis.a245;

import irvine.oeis.a000.A000002;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245937 Index sequence for limit-reversing A000002; see Comments.
 * @author Gregory Morse
 */
public class A245937 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245937() {
    super(1, new A000002(), 0, 1, true, true);
  }
}
