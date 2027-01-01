package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319054 Maximum product of an aperiodic integer partition of n.
 * @author Gregory Morse
 */
public class A319054 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ZERO, (best, p) -> {
      int gcd = 0;
      Z product = Z.ONE;
      for (int i = 0; i < p.length; ) {
        final int start = i++;
        while (i < p.length && p[i] == p[start]) {
          ++i;
        }
        gcd = Functions.GCD.i(gcd, i - start);
        product = product.multiply(Z.valueOf(p[start]).pow(i - start));
      }
      return gcd == 1 ? best.max(product) : best;
    });
  }
}
