package irvine.oeis.a116;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A116928 Number of 1's in all self-conjugate partitions of n.
 * @author Gregory Morse
 */
public class A116928 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ZERO, (sum, p) -> p.length == p[0] && Arrays.equals(p, IntegerPartition.dual(p)) ? sum.add(PartitionUtils.count(p, 1)) : sum);
  }
}
