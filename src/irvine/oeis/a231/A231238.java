package irvine.oeis.a231;

/**
 * A231238 Number of months after which either it is not possible to have a date to fall on the same day of the week, or that it is possible to have a date falling on the same day of the week and the two months have the same number of days, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A231238 extends A231005 {

  /** Construct the sequence. */
  public A231238() {
    super(1, false, m -> m != Match.WEEKDAY);
  }
}
