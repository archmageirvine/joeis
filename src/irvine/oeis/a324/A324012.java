package irvine.oeis.a324;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002872;
import irvine.oeis.transform.BinomialTransform;

/**
 * A324012 Number of self-complementary set partitions of {1, ..., n} with no singletons or cyclical adjacencies (successive elements in the same block, where 1 is a successor of n).
 * @author Gregory Morse
 */
public class A324012 extends Sequence0 {

  // Vladeta Jovovic's g.f. in A324012. The moments of p+q are
  // A002872; a factor p shifts them by 1, and q shifts them by 2.
  private final Sequence mMoments = new A002872();
  private final List<Z> mB = new ArrayList<>();
  private final List<Z> mShifted = new ArrayList<>();
  private final Sequence mShift = new BinomialTransform(new A002872());
  private Z mLast = Z.ZERO;
  private Z mOdd = Z.ZERO;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      mB.add(mMoments.next());
      mShifted.add(mShift.next());
      return Z.ONE;
    }
    if ((mN & 1) != 0) {
      return mOdd;
    }
    final int n = mN / 2 - 1;
    mB.add(mMoments.next());
    mShifted.add(mShift.next());
    // If B is the e.g.f. of A002872 then B' = (exp(x)+exp(2x))*B.
    // Thus shifts 2 and 3 need only the original and first shifted moments.
    Z u = Z.ZERO;
    Z v = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      final Z g1 = mShifted.get(k);
      final Z g2 = mB.get(k + 1).subtract(g1);
      final Z g3 = mShifted.get(k + 1).subtract(g1).subtract(g2);
      final boolean positive = ((n - k) & 1) == 0;
      final Z coeff = Binomial.binomial(n + k + 1, n - k);
      u = u.signedAdd(positive, coeff.multiply(g2).subtract(Binomial.binomial(n + k, n - k).multiply(mB.get(k))));
      v = v.signedAdd(positive, Binomial.binomial(n + k + 2, n - k).multiply(g3).subtract(coeff.multiply(g1)));
    }
    final Z even = u.subtract(mLast);
    mLast = v;
    mOdd = v.subtract(u);
    return even;
  }
}
