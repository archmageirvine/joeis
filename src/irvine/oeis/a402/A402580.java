package irvine.oeis.a402;

import irvine.oeis.FilterPositionSequence;

/**
 * A402580 Positions of 0's in A402581.
 * @author Gregory Morse
 */
public class A402580 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A402580() {
    super(1, new A402581(), 0);
  }
}
