package irvine.oeis.a376;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a013.A013929;

/**
 * A376595 Points of nonzero curvature in the sequence of nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A376595 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376595() {
    super(1, 1, new DifferenceSequence(new DifferenceSequence(new A013929())), NONZERO);
  }
}
