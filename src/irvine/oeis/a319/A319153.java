package irvine.oeis.a319;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319153 Number of integer partitions of n that reduce to 2, meaning their Heinz number maps to 2 under A304464.
 * @author Gregory Morse
 */
public class A319153 extends Sequence1 {

  private int mN = 0;

  private boolean reducesToTwo(final int[] p) {
    if (p.length == 1) {
      return p[0] == 2;
    }
    final int[] counts = new int[p.length];
    int len = 0;
    for (int i = 0; i < p.length; ++i) {
      if (i == 0 || p[i] != p[i - 1]) {
        ++len;
      }
      ++counts[len - 1];
    }
    java.util.Arrays.sort(counts, 0, len);
    return reducesToTwo(java.util.Arrays.copyOf(counts, len));
  }

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> reducesToTwo(p));
  }
}
