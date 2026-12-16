package irvine.oeis.a394;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A394460 Number of partitions p of n such that 2 * (the least multiplicity of the parts of p) is a part of p.
 * @author Gregory Morse
 */
public class A394460 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394460() {
    super(1, false, p -> PartitionUtils.isPart(p, 2L * multiplicity(p, false)));
  }
}
