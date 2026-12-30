package irvine.oeis.a218;

import irvine.oeis.FilterPositionSequence;

/**
 * A218608 The positions of zeros in A218604, i.e., those integers i for which A179016(i) = A173601(i).
 * @author Gregory Morse
 */
public class A218608 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A218608() {
    super(0, 0, new A218604(), 0);
  }
}
