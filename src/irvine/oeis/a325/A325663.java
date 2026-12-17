package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007097;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * A325663 Matula-Goebel numbers of not necessarily regular rooted stars.
 * @author Gregory Morse
 */
public class A325663 extends Sequence1 {

  private final A007097 mPaths = new A007097();
  private final TreeSet<Z> mProducts = new TreeSet<>();
  private final List<Z> mFactors = new ArrayList<>();
  private Z mLast = null;
  private Z mPath = null;

  @Override
  public Z next() {
    // Defer the next (much larger) path code until the current one has been returned.
    if (mLast == null || mLast.equals(mPath)) {
      mPath = mPaths.next();
      mProducts.add(mPath);
    }
    mLast = mProducts.pollFirst();
    if (mLast.equals(mPath) && !mLast.equals(Z.ONE)) {
      mFactors.add(mLast);
    }
    for (final Z p : mFactors) {
      mProducts.add(mLast.multiply(p));
    }
    return mLast;
  }
}
