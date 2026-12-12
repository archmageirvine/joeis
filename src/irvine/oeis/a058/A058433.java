package irvine.oeis.a058;

import irvine.oeis.base.RestrictedSquareRootSequence;

/**
 * A058433 Numbers k such that k^2 contains only digits {0,3,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058433 extends RestrictedSquareRootSequence {

  /** Construct the sequence. */
  public A058433() {
    super(1, 0, 3, 9);
  }
}
