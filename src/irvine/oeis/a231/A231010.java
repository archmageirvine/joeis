package irvine.oeis.a231;

/**
 * A231010 Number of months after which a date can fall on the same day of the week, in the Julian calendar.
 * @author Gregory Morse
 */
public class A231010 extends A231005 {

  /** Construct the sequence. */
  public A231010() {
    super(0, true, m -> m != Match.NONE);
  }
}
