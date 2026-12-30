package irvine.oeis.a231;

/**
 * A231014 Number of months after which it is not possible to have the same calendar for the entire month with the same number of days, in the Julian calendar.
 * @author Gregory Morse
 */
public class A231014 extends A231005 {

  /** Construct the sequence. */
  public A231014() {
    super(1, true, m -> m != Match.FULL);
  }
}
