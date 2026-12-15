package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240495
 * @author Gregory Morse
 */
public class A240495 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240495() {
    super(0, false, p -> hasMultiplicity(p, p[0] - PartitionUtils.min(p)));
  }
}
