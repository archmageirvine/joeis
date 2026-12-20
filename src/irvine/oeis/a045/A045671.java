package irvine.oeis.a045;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A045671 Extension of Beatty sequence; complement of A045672.
 * @author Sean A. Irvine
 */
public class A045671 extends Sequence0 {

  private long mN = -1;

  private final HashSet<Z> mSeen = new HashSet<>();
  private Z mLeast = Z.ZERO;

  private Z mex() {
    while (mSeen.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return mLeast;
  }

  protected Z select(final Z a, final Z b) {
    return a;
  }

  protected long multiplier2() {
    return 2;
  }

  protected long multiplier1() {
    return 2;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      mSeen.add(Z.ZERO);
      return Z.ZERO;
    }
    final Z a = mex();
    mSeen.add(a);
    final Z b = a.multiply(multiplier1()).add(mN * multiplier2());
    mSeen.add(b);
    return select(a, b);
  }
}
