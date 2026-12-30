package irvine.oeis.a231;

/**
 * A231008 Number of months after which it is not possible to have a date falling on the same day of the week, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A231008 extends A231005 {

  /** Construct the sequence. */
  public A231008() {
    super(1, false, m -> m == Match.NONE);
  }
}
