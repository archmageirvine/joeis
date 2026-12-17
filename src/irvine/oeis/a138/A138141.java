package irvine.oeis.a138;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A138141 Numbers with digits in ascending order that differ exactly by 1.
 * @author Georg Fischer
 */
public class A138141 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A138141() {
    super(1, true, n -> !n.isZero() && spaced(n, 1), Selection.ALL);
  }
}
