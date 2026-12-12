package irvine.oeis.a058;

import irvine.oeis.base.RestrictedSquareRootSequence;

/**
 * A058419 Numbers k such that k^2 contains only digits {0,1,7}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058419 extends RestrictedSquareRootSequence {

  /** Construct the sequence. */
  public A058419() {
    super(1, 0, 1, 7);
  }
}
