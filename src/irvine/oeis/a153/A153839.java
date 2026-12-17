package irvine.oeis.a153;

import java.time.Month;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A153839 First Sunday in n-th month of 365-day year starting on Sunday.
 * @author Georg Fischer
 */
public class A153839 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param start day of the week of January 1, with Sunday numbered 0
   */
  protected A153839(final int start) {
    super(1, FINITE, Arrays.stream(Month.values()).mapToInt(m -> 1 + Math.floorMod(1 - start - m.firstDayOfYear(false), 7)).toArray());
  }

  /** Construct the sequence. */
  public A153839() {
    this(0);
  }
}
