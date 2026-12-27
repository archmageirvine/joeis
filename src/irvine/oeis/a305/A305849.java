package irvine.oeis.a305;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A305849 Positions of 2 in the difference sequence of A305847.
 * @author Gregory Morse
 */
public class A305849 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A305849() {
    super(1, 1, new DifferenceSequence(1, new A305847()), 2L);
  }
}
