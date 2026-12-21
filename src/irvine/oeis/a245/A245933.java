package irvine.oeis.a245;

import irvine.oeis.a006.A006337;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245933 Limit-reverse of A006337 (the difference sequence of Beatty sequence for sqrt(2)), with first term as initial block.
 * @author Gregory Morse
 */
public class A245933 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245933() {
    super(1, new A006337(), 0, 1, true, false);
  }
}
