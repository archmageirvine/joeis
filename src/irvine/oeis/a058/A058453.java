package irvine.oeis.a058;

import irvine.oeis.base.RestrictedSquareRootSequence;

/**
 * A058453 Numbers k such that k^2 contains only digits {0,7,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058453 extends RestrictedSquareRootSequence {

  /** Construct the sequence. */
  public A058453() {
    super(1, 0, 7, 9);
  }
}
