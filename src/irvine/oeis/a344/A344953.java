package irvine.oeis.a344;

import irvine.oeis.a341.A341258;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344953 Positions of words in A341258 that end with 1.
 * @author Gregory Morse
 */
public class A344953 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344953() {
    super(A341258.words(), Condition.END_ONE);
  }
}
