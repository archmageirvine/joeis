package irvine.oeis.a351;

/**
 * A351012 Number of even-length integer partitions y of n such that y_i = y_{i+1} for all even i.
 * @author Gregory Morse
 */
public class A351012 extends A351003 {

  /** Construct the sequence. */
  public A351012() {
    super(Gap.ANY, Gap.ZERO, Length.EVEN);
  }
}
