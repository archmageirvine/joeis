package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342741 Positions of words in A341334 that end with 1.
 * @author Gregory Morse
 */
public class A342741 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342741() {
    super(A341334.words(), Condition.END_ONE);
  }
}
