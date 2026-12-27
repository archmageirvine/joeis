package irvine.oeis.a060;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A060955 Highest degree of an irreducible representation of the alternating group A_n of degree n.
 * @author Gregory Morse
 */
public class A060955 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final IntegerPartition part = new IntegerPartition(++mN);
    int[] p;
    Z max = Z.ONE;
    while ((p = part.next()) != null) {
      // Only a self-conjugate partition can split on restriction to A_n.
      if (p[0] >= p.length) {
        final Z d = IntegerPartition.numStandardYoungTableaux(p);
        max = max.max(p[0] == p.length && Arrays.equals(p, IntegerPartition.dual(p)) ? d.divide2() : d);
      }
    }
    return max;
  }
}
