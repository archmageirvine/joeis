package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361343 Numbers k such that A361338(k) = 4.
 * @author Gregory Morse
 */
public class A361343 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361343() {
    super(1, 0, new A361338(), 4);
  }
}
