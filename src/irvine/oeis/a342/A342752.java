package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342752 Positions in A341334 of words in which #0's - #1's is even.
 * @author Gregory Morse
 */
public class A342752 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342752() {
    super(A341334.words(), Condition.EVEN_BALANCE);
  }
}
