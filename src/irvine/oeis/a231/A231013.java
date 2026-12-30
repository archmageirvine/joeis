package irvine.oeis.a231;

/**
 * A231013 Number of months after which it is not possible to have a date falling on the same day of the week, in the Julian calendar.
 * @author Gregory Morse
 */
public class A231013 extends A231005 {

  /** Construct the sequence. */
  public A231013() {
    super(1, true, m -> m == Match.NONE);
  }
}
