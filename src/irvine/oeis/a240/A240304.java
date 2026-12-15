package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A240304
 * @author Gregory Morse
 */
public class A240304 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A240304() {
    super(0, false, p -> multiplicity(p, true) > PartitionUtils.minCount(p));
  }
}
