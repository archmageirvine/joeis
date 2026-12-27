package irvine.oeis.a259;

import java.time.Month;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A259143 Number of distinct digits needed to write the calendar date of n-th day of a non-leap year in decimal representation, without leading zeros.
 * @author Georg Fischer, Gregory Morse
 */
public class A259143 extends FiniteSequence {

  /** Construct the sequence. */
  public A259143() {
    super(1, FINITE, new Z[0]);
    for (final Month month : Month.values()) {
      for (int k = 1; k <= month.length(false); ++k) {
        add(Functions.DISTINCT_DIGIT_COUNT.z(Integer.parseInt(Integer.toString(month.getValue()) + k)));
      }
    }
  }
}
