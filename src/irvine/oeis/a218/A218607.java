package irvine.oeis.a218;

import irvine.oeis.FilterPositionSequence;

/**
 * A218607 The positions of zeros in A218603, i.e., those integers i for which A179016(i) = A213708(i).
 * @author Gregory Morse
 */
public class A218607 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A218607() {
    super(0, 0, new A218603(), 0);
  }
}
