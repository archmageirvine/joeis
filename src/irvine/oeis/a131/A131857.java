package irvine.oeis.a131;

import irvine.oeis.FilterNumberSequence;

/**
 * A131857 Numbers m such that A131852(m) = 1.
 * @author Gregory Morse
 */
public class A131857 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A131857() {
    super(1, 0, k -> A131851.imaginaryIs(k, 1));
  }
}
