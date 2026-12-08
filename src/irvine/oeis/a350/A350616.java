package irvine.oeis.a350;

import irvine.oeis.FilterPositionSequence;

/**
 * A350616 Indices of odd terms in A350877.
 * @author Gregory Morse
 */
public class A350616 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A350616() {
    super(1, 1, new A350877(), ODD);
  }
}
