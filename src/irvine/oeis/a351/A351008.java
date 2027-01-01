package irvine.oeis.a351;

/**
 * A351008 Alternately strict partitions. Number of even-length integer partitions y of n such that y_i &gt; y_{i+1} for all odd i.
 * @author Gregory Morse
 */
public class A351008 extends A351003 {

  /** Construct the sequence. */
  public A351008() {
    super(Gap.POSITIVE, Gap.ANY, Length.EVEN);
  }
}
