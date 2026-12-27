package irvine.oeis.a072;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A072949 Number of permutations p of {1,2,3,...,n} such that Sum_{k=1..n} abs(k-p(k)) = 2n.
 * @author Sean A. Irvine
 */
public class A072949 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Z[] mDiagonal = {Z.ONE};
  private int mN = -1;

  // Contract pairs of steps in the continued fraction for A062869.
  // A step arriving at height h contributes h to half the total distance.
  private void expand(final int limit) {
    final int max = (int) Math.sqrt(limit);
    final List<Polynomial<Z>> paths = new ArrayList<>(Collections.nCopies(max + 2, RING.zero()));
    paths.set(0, RING.one());
    mDiagonal = Arrays.copyOf(mDiagonal, limit + 1);
    for (int n = 1; n <= limit; ++n) {
      Polynomial<Z> up = RING.zero();
      for (int h = 0; h <= Math.min(n, max); ++h) {
        final Polynomial<Z> stay = RING.multiply(paths.get(h), Z.valueOf(2L * h + 1));
        final Polynomial<Z> down = RING.multiply(paths.get(h + 1), Z.valueOf(h + 1).square());
        up = paths.set(h, RING.add(RING.add(up, stay), down).shift(h).truncate(limit));
      }
      mDiagonal[n] = paths.get(0).coeff(n);
    }
  }

  @Override
  public Z next() {
    if (++mN == mDiagonal.length) {
      expand(2 * mDiagonal.length - 1);
    }
    return mDiagonal[mN];
  }
}
