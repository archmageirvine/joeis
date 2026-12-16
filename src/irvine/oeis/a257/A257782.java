package irvine.oeis.a257;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.BelgianNumbers;

/**
 * A257782 Numbers that are not Belgian-0 numbers.
 * @author Gregory Morse
 */
public class A257782 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A257782() {
    super(1, 0, n -> (BelgianNumbers.starts(n) & 1) == 0);
  }
}
