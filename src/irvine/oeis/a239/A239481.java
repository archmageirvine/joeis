package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239481
 * @author Gregory Morse
 */
public class A239481 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239481() {
    super(1, false, p -> separates(p, 2L * PartitionUtils.min(p), 2));
  }
}
