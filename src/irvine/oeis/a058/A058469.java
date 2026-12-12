package irvine.oeis.a058;

import irvine.oeis.base.RestrictedSquareRootSequence;

/**
 * A058469 Numbers k such that k^2 contains only digits {5,8,9}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058469 extends RestrictedSquareRootSequence {

  /** Construct the sequence. */
  public A058469() {
    super(1, 5, 8, 9);
  }
}
