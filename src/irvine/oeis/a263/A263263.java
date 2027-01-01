package irvine.oeis.a263;

import irvine.oeis.FilterPositionSequence;

/**
 * A263263 Row 3 of A263255.
 * @author Gregory Morse
 */
public class A263263 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A263263() {
    super(1, 0, new A263254(), 3);
  }
}
