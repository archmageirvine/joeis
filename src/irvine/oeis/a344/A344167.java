package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344167 Positions in A342910 of words in which #0's - #1's is odd.
 * @author Gregory Morse
 */
public class A344167 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344167() {
    super(A342910.words(), Condition.ODD_BALANCE);
  }
}
