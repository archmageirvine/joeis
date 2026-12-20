package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a018.A018240;
import irvine.oeis.a336.A336398;

/**
 * A375605 Number of composite knots with n crossings.
 * @author Georg Fischer
 */
public class A375605 extends Sequence0 {

  // In the knot tables through eight crossings every composite has two
  // factors with additive crossing numbers. Both are invertible rational
  // knots (at most five crossings). Do not assume this beyond the tables.
  private final A018240 mTypes = new A018240();
  private final Sequence mWithMirrors = new A336398().skip();
  private final Z[] mPrime = new Z[6];
  private final Z[] mChiral = new Z[6];
  private int mN = -1;

  private Z pairs(final Z[] counts, final int k) {
    final int j = mN - k;
    return k == j ? counts[k].multiply(counts[k].add(1)).divide2() : counts[k].multiply(counts[j]);
  }

  @Override
  public Z next() {
    if (++mN > 8) {
      throw new UnsupportedOperationException("No further terms known");
    }
    if (mN >= 3 && mN <= 5) {
      mPrime[mN] = mTypes.next();
      mChiral[mN] = mWithMirrors.next().subtract(mPrime[mN]);
    }
    Z sum = Z.ZERO;
    for (int k = 3; 2 * k <= mN; ++k) {
      // Two chiral factors allow two relative handednesses, even if equal.
      sum = sum.add(pairs(mPrime, k)).add(pairs(mChiral, k));
    }
    return sum;
  }
}
