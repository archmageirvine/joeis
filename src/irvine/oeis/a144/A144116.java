package irvine.oeis.a144;

import irvine.oeis.a006.A006128;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A144116 Number of non-Fibonacci parts in all partitions of n.
 * @author Gregory Morse
 */
public class A144116 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A144116() {
    super(1, new A006128().skip(), (n, v) -> v.subtract(PartitionPartCounts.fibonacci(n, false)));
  }
}
