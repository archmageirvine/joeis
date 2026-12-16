package irvine.oeis.a394;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A394461 Number of partitions p of n such that 3 * (the least multiplicity of the parts of p) is a part of p.
 * @author Gregory Morse
 */
public class A394461 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394461() {
    super(1, false, p -> PartitionUtils.isPart(p, 3L * multiplicity(p, false)));
  }
}
