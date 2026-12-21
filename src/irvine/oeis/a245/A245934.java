package irvine.oeis.a245;

import irvine.oeis.a006.A006337;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245934 Index sequence for limit-reversing the A006337; see Comments.
 * @author Gregory Morse
 */
public class A245934 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245934() {
    super(1, new A006337(), 0, 1, true, true);
  }
}
