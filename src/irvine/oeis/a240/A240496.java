package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240496
 * @author Gregory Morse
 */
public class A240496 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240496() {
    super(0, false, p -> hasMultiplicity(p, 2L * PartitionUtils.min(p)));
  }
}
