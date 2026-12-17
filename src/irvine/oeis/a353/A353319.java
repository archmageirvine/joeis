package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticRows;

/**
 * A353319 Irregular triangle read by rows where T(n,k) is the number of reversed integer partitions of n with k excedances (parts above the diagonal), all zeros removed.
 * @author Gregory Morse
 */
public class A353319 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A353319() {
    super(1, 1, true, p -> {
      int count = 0;
      for (int i = 0; i < p.length; ++i) {
        if (p[p.length - 1 - i] > i + 1) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
