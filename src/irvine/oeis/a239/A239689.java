package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239689 Number of partitions p of n such that if h = max(p) - min(p), then h is an (h,2)-separator of p; see Comments.
 * @author Gregory Morse
 */
public class A239689 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239689() {
    super(1, false, p -> separates(p, p[0] - PartitionUtils.min(p), 2));
  }
}
