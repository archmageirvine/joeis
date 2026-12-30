package irvine.oeis.a230;

import irvine.oeis.a231.A231005;

/**
 * A230995 Number of years after which a date can fall on the same day of the week, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A230995 extends A231005 {

  /** Construct the sequence. */
  public A230995() {
    super(0, true, false, m -> m != Match.NONE);
  }
}
