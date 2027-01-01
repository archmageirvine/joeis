package irvine.oeis.a351;

/**
 * A351594 Number of odd-length integer partitions y of n that are alternately constant, meaning y_i = y_{i+1} for all odd i.
 * @author Gregory Morse
 */
public class A351594 extends A351003 {

  /** Construct the sequence. */
  public A351594() {
    super(Gap.ZERO, Gap.ANY, Length.ODD);
  }
}
