package irvine.oeis.a325;

import irvine.oeis.FilterPositionSequence;

/**
 * A325618 Numbers m such that there exists an integer partition of m whose reciprocal factorial sum is 1.
 * @author Gregory Morse
 */
public class A325618 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A325618() {
    super(1, 1, new A325620(true), t -> !t.isZero());
  }
}
