package irvine.oeis.a351;

/**
 * A351593 Number of odd-length integer partitions of n into parts that are alternately equal and strictly decreasing.
 * @author Gregory Morse
 */
public class A351593 extends A351003 {

  /** Construct the sequence. */
  public A351593() {
    super(Gap.ZERO, Gap.POSITIVE, Length.ODD);
  }
}
