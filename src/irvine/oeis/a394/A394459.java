package irvine.oeis.a394;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A394459 Number of partitions p of n such that 3 * (the greatest multiplicity of the parts of p) is a part of p.
 * @author Gregory Morse
 */
public class A394459 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394459() {
    super(1, false, p -> PartitionUtils.isPart(p, 3L * multiplicity(p, true)));
  }
}
