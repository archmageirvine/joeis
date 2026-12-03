package irvine.oeis.a378;

import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SquarefreeGapSequence;

/**
 * A378593 Number of squarefree k between consecutive powerful numbers (inclusive).
 * @author Gregory Morse
 */
public class A378593 extends SquarefreeGapSequence {

  /** Construct the sequence. */
  public A378593() {
    super(1, new A001694(), true);
  }
}
