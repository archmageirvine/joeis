package irvine.oeis.a239;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A239513 Number of partitions p of n such that if h = (number of parts of p), then h is an (h,0)-separator of p; see Comments.
 * @author Gregory Morse
 */
public class A239513 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239513() {
    super(1, false, p -> separates(p, p.length, 0));
  }
}
