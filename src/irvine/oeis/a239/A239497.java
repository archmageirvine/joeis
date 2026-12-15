package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239497
 * @author Gregory Morse
 */
public class A239497 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239497() {
    super(1, false, p -> separates(p, PartitionUtils.min(p), 1));
  }
}
