package irvine.oeis.a189;

import java.time.Month;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A189916 Sequence for finding the day of the week for the first day of the month in leap years.
 * @author Georg Fischer
 */
public class A189916 extends FiniteSequence {

  /** Construct the sequence. */
  public A189916() {
    super(1, FINITE, Arrays.stream(Month.values()).mapToInt(m -> (m.firstDayOfYear(true) - 1) % 7).toArray());
  }
}
