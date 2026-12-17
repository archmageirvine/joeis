package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticRows;

/**
 * A365067 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n whose odd parts sum to k, for k ranging from mod(n,2) to n in steps of 2.
 * @author Gregory Morse
 */
public class A365067 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A365067() {
    super(0, 0, true, p -> {
      int sum = 0;
      for (final int v : p) {
        if ((v & 1) != 0) {
          sum += v;
        }
      }
      return Z.valueOf(sum);
    });
  }
}
