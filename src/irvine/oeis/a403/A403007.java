package irvine.oeis.a403;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403007 Numbers that are area + hypotenuse of a primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A403007 extends Sequence1 {

  private final TreeSet<Z> mValues = new TreeSet<>();
  private long mU = 1;
  private Z mLast = Z.ZERO;

  private static Z g(final long u, final long v) {
    final Z bigU = Z.valueOf(u);
    final Z bigV = Z.valueOf(v);
    return bigU.square().subtract(bigV.square()).multiply(bigU).multiply(bigV).add(bigU.square()).add(bigV.square());
  }

  @Override
  public Z next() {
    while (true) {
      final Z lowerBound = g(mU + 1, 1);
      if (!mValues.isEmpty() && mValues.first().compareTo(lowerBound) < 0) {
        mLast = mValues.pollFirst();
        return mLast;
      }
      ++mU;
      for (long v = 1 + (mU & 1); v < mU; v += 2) {
        if (Functions.GCD.l(mU, v) == 1) {
          final Z r = g(mU, v);
          if (r.compareTo(mLast) > 0) {
            mValues.add(r);
          }
        }
      }
    }
  }
}
