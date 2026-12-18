package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087818 Consider numbers x = 4*n + 1 which are of the form x = y^2 + z^2 with y &lt;= z; sequence gives smallest value of y.
 * @author Sean A. Irvine
 */
public class A087818 extends Sequence1 {

  private long mN = -3;

  @Override
  public Z next() {
    while (true) {
      mN += 4;
      for (long y = 1; y * y <= mN; ++y) {
        final long z = mN - y * y;
        if (Predicates.SQUARE.is(z)) {
          return Z.valueOf(y);
        }
      }
    }
  }
}
