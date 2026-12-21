package irvine.oeis.a325;

import irvine.oeis.FilterPositionSequence;

/**
 * A325601 Positions of 2 in A325599.
 * @author Gregory Morse
 */
public class A325601 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A325601() {
    super(1, 1, new A325599(), 2);
  }
}
