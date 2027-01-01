package irvine.oeis.a193;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A193513 Number of partitions of n into parts having at least one common digit in decimal representation.
 * @author Gregory Morse
 */
public class A193513 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> {
      int mask = 1023;
      for (int k : p) {
        int digits = 0;
        while (k != 0) {
          digits |= 1 << (k % 10);
          k /= 10;
        }
        mask &= digits;
        if (mask == 0) {
          return false;
        }
      }
      return true;
    });
  }
}
