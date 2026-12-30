package irvine.oeis.a231;

/**
 * A231007 Number of months after which a date can fall on the same day of the week, but it is not possible that the two months have the same number of days, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A231007 extends A231005 {

  /** Construct the sequence. */
  public A231007() {
    super(1, false, m -> m == Match.WEEKDAY);
  }
}
