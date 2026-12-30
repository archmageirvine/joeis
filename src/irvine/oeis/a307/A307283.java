package irvine.oeis.a307;

import irvine.oeis.FilterPositionSequence;

/**
 * A307283 P-positions (indices of 0 values) along the spiral in A307282.
 * @author Gregory Morse
 */
public class A307283 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A307283() {
    super(1, 0, new A307282(), ZERO);
  }
}
