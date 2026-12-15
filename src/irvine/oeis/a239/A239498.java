package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239498
 * @author Gregory Morse
 */
public class A239498 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239498() {
    super(1, false, p -> separates(p, 2L * PartitionUtils.min(p), 1));
  }
}
