package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361341 Numbers k such that A361338(k) = 2.
 * @author Gregory Morse
 */
public class A361341 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361341() {
    super(1, 0, new A361338(), 2);
  }
}
