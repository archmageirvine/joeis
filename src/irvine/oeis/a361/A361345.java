package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361345 Numbers k such that A361338(k) = 6.
 * @author Gregory Morse
 */
public class A361345 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361345() {
    super(1, 0, new A361338(), 6);
  }
}
