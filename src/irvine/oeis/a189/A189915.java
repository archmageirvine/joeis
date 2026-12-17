package irvine.oeis.a189;

import java.time.Month;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A189915 Sequence for finding the day of the week for the first day of the month in a common (non-leap) year.
 * @author Georg Fischer
 */
public class A189915 extends FiniteSequence {

  /** Construct the sequence. */
  public A189915() {
    super(1, FINITE, Arrays.stream(Month.values()).mapToInt(m -> (m.firstDayOfYear(false) - 1) % 7).toArray());
  }
}
