package irvine.oeis.a350;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A350776 Nonnegative integers whose balanced ternary expansion has no two consecutive nonzero digits.
 * @author Gregory Morse
 */
public class A350776 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A350776() {
    super(1, 0, TernaryWord::separated);
  }
}
