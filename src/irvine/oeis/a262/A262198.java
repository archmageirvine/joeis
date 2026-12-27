package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A262198 Numbers such that the number of distinct palindromes contained as substring in their decimal representation differs from the length thereof.
 * @author Gregory Morse
 */
public class A262198 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A262198() {
    super(1, n -> DigitSetRows.palindromes(n).length != Functions.DIGIT_LENGTH.i(10, n));
  }
}
