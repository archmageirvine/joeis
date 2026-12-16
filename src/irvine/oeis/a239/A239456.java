package irvine.oeis.a239;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A239456 Number of partitions p of n such that if h = max(p), then h is an (h,2)-separator of p; see Comments.
 * @author Gregory Morse
 */
public class A239456 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239456() {
    super(1, false, p -> separates(p, p[0], 2));
  }
}
