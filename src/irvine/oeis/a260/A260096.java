package irvine.oeis.a260;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A260096 Numbers whose decimal and hexadecimal representations both have strictly decreasing digits.
 * @author Georg Fischer
 */
public class A260096 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A260096() {
    super(1, false, n -> ordered(n, 16, false), Selection.ALL);
  }
}
