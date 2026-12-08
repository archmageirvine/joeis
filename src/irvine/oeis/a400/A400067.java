package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A400067 Number of partitions of n such that (greatest part) - (least part) &gt;= 4.
 * @author Gregory Morse
 */
public class A400067 extends LambdaSequence {

  /** Construct the sequence. */
  public A400067() {
    this(new PartitionExtremalPartCounts(0, 0, m -> m + 3L, false));
  }

  private A400067(final PartitionExtremalPartCounts counts) {
    super(1, n -> Functions.PARTITIONS.z(n).subtract(counts.a(n)));
  }
}
