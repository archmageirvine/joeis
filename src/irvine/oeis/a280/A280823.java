package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A280823 Numbers with an odd number of digits and with an odd number of distinct digits.
 * @author Gregory Morse
 */
public class A280823 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A280823() {
    super(1, 0, n -> (Functions.DIGIT_LENGTH.i(10, n) & 1) == 1 && (Functions.DISTINCT_DIGIT_COUNT.i(10, n) & 1) == 1);
  }
}
