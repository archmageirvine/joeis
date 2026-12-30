package irvine.oeis.a230;

import irvine.oeis.a231.A231005;

/**
 * A230996 Number of years after which an entire year can have the same calendar, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A230996 extends A231005 {

  /** Construct the sequence. */
  public A230996() {
    super(0, true, false, m -> m == Match.FULL);
  }
}
