package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361349 Numbers k such that A361338(k) = 10.
 * @author Gregory Morse
 */
public class A361349 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361349() {
    super(1, 0, new A361338(), 10);
  }
}
