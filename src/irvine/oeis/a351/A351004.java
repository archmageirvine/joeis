package irvine.oeis.a351;

/**
 * A351004 Alternately constant partitions. Number of integer partitions y of n such that y_i = y_{i+1} for all odd i.
 * @author Gregory Morse
 */
public class A351004 extends A351003 {

  /** Construct the sequence. */
  public A351004() {
    super(Gap.ZERO, Gap.ANY, Length.ALL);
  }
}
