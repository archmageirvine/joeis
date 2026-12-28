package irvine.oeis.a350;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350682 M\u00f6bius values of triangular numbers under divisibility relation.
 * @author Gregory Morse
 */
public class A350682 extends Sequence1 {

  private final ArrayList<Z> mMobius = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mMobius.size() + 1;
    final long t = n * (n + 1L);
    Z mu = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = 1; k < n; ++k) {
      if (t % (k * (k + 1L)) == 0) {
        mu = mu.subtract(mMobius.get(k - 1));
      }
    }
    mMobius.add(mu);
    return mu;
  }
}
