package irvine.oeis.a304;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A304716 Number of integer partitions of n whose distinct parts are connected.
 * @author Gregory Morse
 */
public class A304716 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> p[0] == 1 || (p[p.length - 1] > 1 && PartitionConnectivity.connected(p)));
  }
}
