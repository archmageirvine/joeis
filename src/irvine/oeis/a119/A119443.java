package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a048.A048996;

/**
 * A119443 Triangle T(n,k) read by rows: number of ordered lists of unordered partitions whose sums are given by the k-th partition of n listed in Abramowitz and Stegun order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A119443 extends Combiner {

  /** Construct the sequence. */
  public A119443() {
    super(0, new A119441().prepend(1), new A048996(), Z::multiply);
  }
}
