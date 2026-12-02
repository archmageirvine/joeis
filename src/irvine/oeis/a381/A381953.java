package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381953 Numbers k such that A381952(k) = 2.
 * @author Gregory Morse
 */
public class A381953 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381953() {
    super(1, 1, new A381952(), 2);
  }
}
