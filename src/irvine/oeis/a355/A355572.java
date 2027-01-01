package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A355572 Largest LCM of partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A355572 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ONE, (best, p) -> {
      for (final int part : p) {
        if ((part & 1) == 0) {
          return best;
        }
      }
      return best.max(Functions.LCM.z(p));
    });
  }
}
