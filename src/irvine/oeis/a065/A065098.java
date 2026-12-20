package irvine.oeis.a065;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A065098 Sum of reciprocals of terms in period of continued fraction for sqrt(n) is an integer.
 * @author Georg Fischer
 */
public class A065098 extends Sequence1 {

  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      final long root = Functions.SQRT.l(++mN);
      if (root * root != mN) {
        long p = 0;
        long q = 1;
        long a = root;
        Q sum = Q.ZERO;
        do {
          p = q * a - p;
          q = (mN - p * p) / q;
          a = (root + p) / q;
          sum = sum.add(new Q(1, a));
        } while (a != 2 * root);
        if (sum.isInteger()) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
