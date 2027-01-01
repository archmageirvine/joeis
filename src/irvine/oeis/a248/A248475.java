package irvine.oeis.a248;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A248475 Number of pairs of partitions of n that are successors in reverse lexicographic order, but incomparable in dominance (natural, majorization) ordering.
 * @author Gregory Morse
 */
public class A248475 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final IntegerPartition ip = new IntegerPartition(++mN);
    int[] previous = ip.next();
    int[] p;
    long count = 0;
    while ((p = ip.next()) != null) {
      if (!IntegerPartition.ge(previous, p)) {
        ++count;
      }
      previous = p;
    }
    return Z.valueOf(count);
  }
}
