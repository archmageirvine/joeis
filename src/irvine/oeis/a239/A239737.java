package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239737
 * @author Gregory Morse
 */
public class A239737 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239737() {
    super(0, false, p -> PartitionUtils.isPart(p, PartitionUtils.singleCount(p)) || PartitionUtils.isPart(p, PartitionUtils.multiCount(p)));
  }
}
