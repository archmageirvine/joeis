package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361344 Numbers k such that A361338(k) = 5.
 * @author Gregory Morse
 */
public class A361344 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361344() {
    super(1, 0, new A361338(), 5);
  }
}
