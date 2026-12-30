package irvine.oeis.a231;

/**
 * A231009 Number of months after which it is not possible to have the same calendar for the entire month with the same number of days, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A231009 extends A231005 {

  /** Construct the sequence. */
  public A231009() {
    super(1, false, m -> m != Match.FULL);
  }
}
