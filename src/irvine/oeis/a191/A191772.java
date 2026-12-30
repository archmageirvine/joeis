package irvine.oeis.a191;

import irvine.oeis.FilterPositionSequence;

/**
 * A191772 Positions of 2 in A191770.
 * @author Gregory Morse
 */
public class A191772 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A191772() {
    super(1, 1, new A191770(), 2);
  }
}
