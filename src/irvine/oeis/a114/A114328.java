package irvine.oeis.a114;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A114328 Number of partitions p of n such that max(p) does not exceed the square of min(p).
 * @author Gregory Morse
 */
public class A114328 extends LambdaSequence {

  /** Construct the sequence. */
  public A114328() {
    super(1, new PartitionExtremalPartCounts(0, 0, m -> (long) m * m, false)::a);
  }
}
