package irvine.oeis.a230;

import irvine.oeis.a231.A231005;

/**
 * A230997 Number of years after which it is possible to have a date falling on same day of the week, but the entire year does not have the same calendar, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A230997 extends A231005 {

  /** Construct the sequence. */
  public A230997() {
    super(1, true, false, m -> m == Match.WEEKDAY);
  }
}
