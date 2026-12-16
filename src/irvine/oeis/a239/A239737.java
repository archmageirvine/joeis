package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239737 Number of partitions p of n such that the number of numbers having multiplicity 1 in p is a part or the number of numbers having multiplicity &gt; 1 is a part.
 * @author Gregory Morse
 */
public class A239737 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239737() {
    super(0, false, p -> PartitionUtils.isPart(p, PartitionUtils.singleCount(p)) || PartitionUtils.isPart(p, PartitionUtils.multiCount(p)));
  }
}
