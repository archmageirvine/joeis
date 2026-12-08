package irvine.oeis.a131;

import irvine.oeis.FilterNumberSequence;

/**
 * A131855 Numbers m such that A131852(m) = 0.
 * @author Gregory Morse
 */
public class A131855 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A131855() {
    super(1, 0, k -> A131851.imaginaryIs(k, 0));
  }
}
