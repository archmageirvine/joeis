package irvine.oeis.a191;

import irvine.oeis.FilterPositionSequence;

/**
 * A191773 Positions of 3 in A191770.
 * @author Gregory Morse
 */
public class A191773 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A191773() {
    super(1, 1, new A191770(), 3);
  }
}
