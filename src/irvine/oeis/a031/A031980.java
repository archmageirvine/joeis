package irvine.oeis.a031;

import java.util.LinkedHashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A031980 a(n) is the smallest number &gt;= 1 not occurring earlier and not the sum of cubes of two distinct earlier terms.
 * @author Sean A. Irvine
 */
public class A031980 extends Sequence1 {

  private final LinkedHashSet<Z> mCubes = new LinkedHashSet<>();
  private Z mN = Z.ZERO;

  private boolean forbidden(final Z n) {
    for (final Z cube : mCubes) {
      final Z other = n.subtract(cube);
      if (other.compareTo(cube) <= 0) {
        break;
      }
      if (mCubes.contains(other)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (forbidden(mN));
    mCubes.add(mN.pow(3));
    return mN;
  }
}
