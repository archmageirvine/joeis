package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A399993 allocated for Sajid Hussain.
 * @author Sean A. Irvine
 */
public class A399993 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Z d = Z.valueOf(6 * mN - 3);
    long y = 1;
    while (true) {
      final Z y2 = Z.valueOf(++y).square();
      if (Functions.SIGMA0.z(y2).equals(d)) {
        for (long x = 1; x < y; ++x) {
          final Z x2 = Z.valueOf(x).square();
          final Z z2 = y2.multiply2().subtract(x2);
          if (Predicates.SQUARE.is(z2) && Functions.SIGMA0.z(x2).equals(d) && Functions.SIGMA0.z(z2).equals(d)) {
            return y2;
          }
        }
      }
    }
  }
}
