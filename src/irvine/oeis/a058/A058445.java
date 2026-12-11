package irvine.oeis.a058;

import irvine.oeis.base.RestrictedSquareRootSequence;

/**
 * A058445 Numbers k such that k^2 contains only digits {0,5,6}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058445 extends RestrictedSquareRootSequence {

  /** Construct the sequence. */
  public A058445() {
    super(1, 0, 5, 6);
  }
}
