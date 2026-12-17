package irvine.oeis.a130;

import java.time.Month;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A130447 Numbering the days of a 365-day year from 1 (Jan 01) to 365 (Dec 31), these are the days that start months.
 * @author Georg Fischer
 */
public class A130447 extends FiniteSequence {

  /** Construct the sequence. */
  public A130447() {
    super(1, FINITE, Arrays.stream(Month.values()).mapToInt(m -> m.firstDayOfYear(false)).toArray());
  }
}
