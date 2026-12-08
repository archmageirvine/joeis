package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361348 Numbers k such that A361338(k) = 9.
 * @author Gregory Morse
 */
public class A361348 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361348() {
    super(1, 0, new A361338(), 9);
  }
}
