package irvine.oeis.a340;

import irvine.oeis.FilterPositionSequence;

/**
 * A340150 Positions of ones in A340149.
 * @author Gregory Morse
 */
public class A340150 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A340150() {
    super(1, 1, new A340149(), 1);
  }
}
