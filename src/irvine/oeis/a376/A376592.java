package irvine.oeis.a376;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005117;

/**
 * A376592 Points of nonzero curvature in the sequence of squarefree numbers (A005117).
 * @author Gregory Morse
 */
public class A376592 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376592() {
    super(1, 1, new DifferenceSequence(new DifferenceSequence(new A005117())), NONZERO);
  }
}
