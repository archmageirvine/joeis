package irvine.oeis.a058;

import irvine.oeis.base.RestrictedSquareRootSequence;

/**
 * A058471 Numbers k such that k^2 contains only digits {7,8,9}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058471 extends RestrictedSquareRootSequence {

  /** Construct the sequence. */
  public A058471() {
    super(1, 7, 8, 9);
  }
}
