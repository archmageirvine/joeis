package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239498 Number of partitions p of n such that if h = 2*min(p), then h is an (h,1)-separator of p; see Comments.
 * @author Gregory Morse
 */
public class A239498 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239498() {
    super(1, false, p -> separates(p, 2L * PartitionUtils.min(p), 1));
  }
}
