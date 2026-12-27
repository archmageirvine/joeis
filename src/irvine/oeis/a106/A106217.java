package irvine.oeis.a106;

import irvine.oeis.FilterPositionSequence;

/**
 * A106217 Positions of 1's in A106216.
 * @author Gregory Morse
 */
public class A106217 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A106217() {
    super(0, 0, new A106216(), 1);
  }
}
