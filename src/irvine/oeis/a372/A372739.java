package irvine.oeis.a372;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A372739 a(n) is the number of possible values of k such that the sum of aliquot coreful divisors of k (A336563) is n.
 * @author Gregory Morse
 */
public class A372739 extends Sequence1 {

  private int mN = 0;
  private int[] mCounts = new int[1];

  private void expand() {
    final int limit = Math.multiplyExact(mCounts.length, 2);
    mCounts = new int[limit];
    final boolean[] squarefree = new boolean[limit];
    for (int j = 1; j <= (limit - 1) / 2; ++j) {
      squarefree[j] = Predicates.SQUARE_FREE.is(j);
    }
    // Write k = t * rad(t) * j with j squarefree and coprime to t.
    // The proper sum is j * rad(t) * (sigma(t) - t), at least t
    // for t > 1 since t divided by its least prime is a proper divisor.
    for (int t = 1; t < limit; ++t) {
      final FactorSequence fs = Jaguar.factor(t);
      final Z rad = fs.squareFreeKernel();
      final Z sum = rad.multiply(fs.sigma().subtract(t));
      if (t > 1 && sum.compareTo(limit) < 0) {
        final int step = sum.intValueExact();
        for (int j = 1; j <= (limit - 1) / step; ++j) {
          if (squarefree[j] && Functions.GCD.i(j, t) == 1) {
            ++mCounts[j * step];
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      expand();
    }
    return Z.valueOf(mCounts[mN]);
  }
}
