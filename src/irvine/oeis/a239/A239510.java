package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239510 Number of partitions p of n such that if h = min(p), then h is an (h,0)-separator of p; see Comments.
 * @author Gregory Morse
 */
public class A239510 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239510() {
    super(1, false, p -> separates(p, PartitionUtils.min(p), 0));
  }
}
