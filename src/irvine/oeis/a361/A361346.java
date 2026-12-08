package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361346 Numbers k such that A361338(k) = 7.
 * @author Gregory Morse
 */
public class A361346 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361346() {
    super(1, 0, new A361338(), 7);
  }
}
