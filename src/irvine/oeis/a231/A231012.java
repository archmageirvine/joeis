package irvine.oeis.a231;

/**
 * A231012 Number of months after which a date can fall on the same day of the week, but it is not possible that the two months have the same number of days, in the Julian calendar.
 * @author Gregory Morse
 */
public class A231012 extends A231005 {

  /** Construct the sequence. */
  public A231012() {
    super(1, true, m -> m == Match.WEEKDAY);
  }
}
