package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A400066 Number of partitions of n such that (greatest part) - (least part) &gt;= 3.
 * @author Gregory Morse
 */
public class A400066 extends LambdaSequence {

  /** Construct the sequence. */
  public A400066() {
    this(new PartitionExtremalPartCounts(0, 0, m -> m + 2L, false));
  }

  private A400066(final PartitionExtremalPartCounts counts) {
    super(1, n -> Functions.PARTITIONS.z(n).subtract(counts.a(n)));
  }
}
