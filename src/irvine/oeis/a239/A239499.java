package irvine.oeis.a239;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A239499 Number of partitions p of n such that if h = (number of parts of p), then h is an (h,2)-separator of p; see Comments.
 * @author Gregory Morse
 */
public class A239499 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239499() {
    super(1, false, p -> separates(p, p.length, 2));
  }
}
