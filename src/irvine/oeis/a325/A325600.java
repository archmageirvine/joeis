package irvine.oeis.a325;

import irvine.oeis.FilterPositionSequence;

/**
 * A325600 Positions of 1 in A325599.
 * @author Gregory Morse
 */
public class A325600 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A325600() {
    super(1, 1, new A325599(), 1);
  }
}
