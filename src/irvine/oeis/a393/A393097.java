package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393097 Number of partitions p of n such that max(p) &gt; 3*min(p).
 * @author Gregory Morse
 */
public class A393097 extends LambdaSequence {

  /** Construct the sequence. */
  public A393097() {
    this(new PartitionExtremalPartCounts(0, 0, m -> 3L * m, false));
  }

  private A393097(final PartitionExtremalPartCounts counts) {
    super(1, n -> Functions.PARTITIONS.z(n).subtract(counts.a(n)));
  }
}
