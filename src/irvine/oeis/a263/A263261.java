package irvine.oeis.a263;

import irvine.oeis.FilterPositionSequence;

/**
 * A263261 Row 1 of A263255.
 * @author Gregory Morse
 */
public class A263261 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A263261() {
    super(1, 0, new A263254(), 1);
  }
}
