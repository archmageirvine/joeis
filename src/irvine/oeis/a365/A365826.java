package irvine.oeis.a365;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A365826
 * @author Gregory Morse
 */
public class A365826 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A365826() {
    super(0, true, p -> strict(p) && p.length != 2 && ((sum(p) & 1) != 0 || !PartitionUtils.isPart(p, sum(p) / 2)));
  }
}
