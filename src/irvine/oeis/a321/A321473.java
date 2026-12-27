package irvine.oeis.a321;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A321473 Nonnegative numbers whose nonzero digits in ternary expansion are palindromic.
 * @author Gregory Morse
 */
public class A321473 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A321473() {
    super(1, 0, n -> TernaryDigitTransform.reorder(n, TernaryDigitTransform.Order.REVERSE).compareTo(n) == 0);
  }
}
