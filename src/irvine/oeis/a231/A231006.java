package irvine.oeis.a231;

/**
 * A231006 Number of months after which a date can fall on the same day of the week, and the two months can have the same number of days, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A231006 extends A231005 {

  /** Construct the sequence. */
  public A231006() {
    super(0, false, m -> m == Match.FULL);
  }
}
