package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087819 z values corresponding to A087818.
 * @author Sean A. Irvine
 */
public class A087819 extends Sequence1 {

  private long mN = -3;

  @Override
  public Z next() {
    while (true) {
      mN += 4;
      for (long y = 1; y * y <= mN; ++y) {
        final long z = mN - y * y;
        if (Predicates.SQUARE.is(z)) {
          return Functions.SQRT.z(z);
        }
      }
    }
  }
}
