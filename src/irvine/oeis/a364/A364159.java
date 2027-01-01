package irvine.oeis.a364;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A364159 Number of integer partitions of n - 1 containing fewer 1's than any other part.
 * @author Gregory Morse
 */
public class A364159 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    return IntegerPartition.count(mN - 1, p -> {
      int end = p.length;
      while (end > 0 && p[end - 1] == 1) {
        --end;
      }
      final int ones = p.length - end;
      while (end > 0) {
        final int start = --end;
        while (end > 0 && p[end - 1] == p[start]) {
          --end;
        }
        if (start - end + 1 <= ones) {
          return false;
        }
      }
      return true;
    });
  }
}
