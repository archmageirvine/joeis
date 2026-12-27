package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A280826 Numbers with an even number of digits and with an odd number of distinct digits.
 * @author Gregory Morse
 */
public class A280826 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A280826() {
    super(1, 1, n -> (Functions.DIGIT_LENGTH.i(10, n) & 1) == 0 && (Functions.DISTINCT_DIGIT_COUNT.i(10, n) & 1) == 1);
  }
}
