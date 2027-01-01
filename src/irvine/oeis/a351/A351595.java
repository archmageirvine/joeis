package irvine.oeis.a351;

/**
 * A351595 Number of odd-length integer partitions y of n such that y_i &gt; y_{i+1} for all even i.
 * @author Gregory Morse
 */
public class A351595 extends A351003 {

  /** Construct the sequence. */
  public A351595() {
    super(Gap.ANY, Gap.POSITIVE, Length.ODD);
  }
}
