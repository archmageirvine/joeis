package irvine.oeis.a230;

import irvine.oeis.a231.A231005;

/**
 * A230998 Number of years after which it is not possible to have a date falling on the same day of the week, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A230998 extends A231005 {

  /** Construct the sequence. */
  public A230998() {
    super(1, true, false, m -> m == Match.NONE);
  }
}
