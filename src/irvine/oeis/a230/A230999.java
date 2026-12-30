package irvine.oeis.a230;

import irvine.oeis.a231.A231005;

/**
 * A230999 Number of years after which it is not possible to have the same calendar for the entire year, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A230999 extends A231005 {

  /** Construct the sequence. */
  public A230999() {
    super(1, true, false, m -> m != Match.FULL);
  }
}
