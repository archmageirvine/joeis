package irvine.oeis.a376;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a002.A002808;

/**
 * A376603 Points of nonzero curvature in the sequence of composite numbers (A002808).
 * @author Gregory Morse
 */
public class A376603 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376603() {
    super(1, 1, new DifferenceSequence(new DifferenceSequence(new A002808())), NONZERO);
  }
}
