package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A295101 Number of squarefree sqrt(n)-smooth numbers &lt;= n.
 * @author Gregory Morse
 */
public class A295101 extends Sequence1 {

  private long mN;
  private long mCount;

  @Override
  public Z next() {
    final long p = Functions.GPF.l(++mN);
    if (mN == 1 || (p <= mN / p && Predicates.SQUARE_FREE.is(mN))) {
      ++mCount;
    }
    if (mN > 1 && p == mN / p) {
      for (long k = 1; k < p; ++k) {
        if (Predicates.SQUARE_FREE.is(k)) {
          ++mCount;
        }
      }
    }
    return Z.valueOf(mCount);
  }
}
