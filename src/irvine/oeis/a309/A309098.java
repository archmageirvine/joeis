package irvine.oeis.a309;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A309098 Number of partitions of n avoiding the partition (4,3).
 * @author Gregory Morse
 */
public class A309098 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> {
      for (final int k : p) {
        if (k >= 3 && k != p[0]) {
          return false;
        }
      }
      return true;
    });
  }
}
