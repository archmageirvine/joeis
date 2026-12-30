package irvine.oeis.a231;

/**
 * A231011 Number of months after which a date can fall on the same day of the week, and the two months can have the same number of days, in the Julian calendar.
 * @author Gregory Morse
 */
public class A231011 extends A231005 {

  /** Construct the sequence. */
  public A231011() {
    super(0, true, m -> m == Match.FULL);
  }
}
