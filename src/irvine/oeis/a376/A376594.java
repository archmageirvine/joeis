package irvine.oeis.a376;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a013.A013929;

/**
 * A376594 Inflection and undulation points in the sequence of nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A376594 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376594() {
    super(1, 1, new DifferenceSequence(new DifferenceSequence(new A013929())), 0);
  }
}
