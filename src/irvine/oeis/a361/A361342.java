package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361342 Numbers k such that A361338(k) = 3.
 * @author Gregory Morse
 */
public class A361342 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361342() {
    super(1, 0, new A361338(), 3);
  }
}
