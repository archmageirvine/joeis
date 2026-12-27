package irvine.oeis.a106;

import irvine.oeis.FilterPositionSequence;

/**
 * A106218 Positions of 2's in A106216.
 * @author Gregory Morse
 */
public class A106218 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A106218() {
    super(0, 0, new A106216(), 2);
  }
}
