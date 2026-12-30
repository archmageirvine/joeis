package irvine.oeis.a231;

/**
 * A231236 Number of years after which it is either not possible to have a date falling on same day of the week, or the entire year can have the same calendar, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A231236 extends A231005 {

  /** Construct the sequence. */
  public A231236() {
    super(1, true, false, m -> m != Match.WEEKDAY);
  }
}
