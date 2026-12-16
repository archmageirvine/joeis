package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A240303 Number of partitions of n such that (maximal multiplicity of parts) = (multiplicity of the least part).
 * @author Gregory Morse
 */
public class A240303 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A240303() {
    super(0, false, p -> multiplicity(p, true) == PartitionUtils.minCount(p));
  }
}
