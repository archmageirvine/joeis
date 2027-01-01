package irvine.oeis.a320;

import irvine.oeis.FilterPositionSequence;

/**
 * A320928 Positions of 0 in A320927.
 * @author Gregory Morse
 */
public class A320928 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A320928() {
    super(1, 1, new A320927(), 0);
  }
}
