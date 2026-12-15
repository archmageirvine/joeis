package irvine.oeis.a394;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A394461
 * @author Gregory Morse
 */
public class A394461 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394461() {
    super(1, false, p -> PartitionUtils.isPart(p, 3L * multiplicity(p, false)));
  }
}
