package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A280825 Numbers with an odd number of digits and with an even number of distinct digits.
 * @author Gregory Morse
 */
public class A280825 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A280825() {
    super(1, k -> (Functions.DIGIT_LENGTH.i(10, k) & 1) == 1 && (Functions.DISTINCT_DIGIT_COUNT.i(10, k) & 1) == 0);
  }
}
