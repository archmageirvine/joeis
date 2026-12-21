package irvine.oeis.a246;

import irvine.oeis.a006.A006337;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A246140 Limiting block extension of  A006337 (difference sequence of the Beatty sequence for sqrt(2)) with first term as initial block.
 * @author Gregory Morse
 */
public class A246140 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A246140() {
    super(1, new A006337(), 0, 1, false, false);
  }
}
