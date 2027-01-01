package irvine.oeis.a320;

import irvine.oeis.FilterPositionSequence;

/**
 * A320929 Positions of 1 in A320927.
 * @author Gregory Morse
 */
public class A320929 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A320929() {
    super(1, 1, new A320927(), 1);
  }
}
