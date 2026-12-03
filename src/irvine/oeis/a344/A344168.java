package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344168 Positions in A342910 of words where #0's - #1's is even.
 * @author Gregory Morse
 */
public class A344168 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344168() {
    super(A342910.words(), Condition.EVEN_BALANCE);
  }
}
