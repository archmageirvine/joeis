package irvine.oeis.a394;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A394458 Number of partitions p of n such that 2 * (the greatest multiplicity of the parts of p) is a part of p.
 * @author Gregory Morse
 */
public class A394458 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394458() {
    super(1, false, p -> PartitionUtils.isPart(p, 2L * multiplicity(p, true)));
  }
}
