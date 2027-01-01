package irvine.oeis.a241;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A241408 a(n) is the number of partitions of n such that the number of parts having multiplicity &gt; 1 is a part.
 * @author Gregory Morse
 */
public class A241408 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A241408() {
    super(0, false, p -> PartitionUtils.isPart(p, PartitionUtils.multiCount(p)));
  }
}
