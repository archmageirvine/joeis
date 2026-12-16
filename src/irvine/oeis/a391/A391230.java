package irvine.oeis.a391;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A391230 Number of integer partitions of n &gt; 0 such that the least and greatest parts are not both odd (equivalently, their product is even).
 * @author Gregory Morse
 */
public class A391230 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A391230() {
    super(1, false, p -> (p[0] & PartitionUtils.min(p) & 1) == 0);
  }
}
