package irvine.oeis.a306;

import java.util.ArrayList;
import java.util.TreeSet;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A306513 The number of unordered pairs of coprime integers q and r such that phi(q) + phi(r) = 2n.
 * @author Gregory Morse
 */
public class A306513 extends Sequence1 {

  private final ArrayList<TreeSet<Z>> mInverse = new ArrayList<>();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    while (mInverse.size() < 2 * mN - 1) {
      mInverse.add(InverseEuler.inversePhi(mInverse.size() + 1));
    }
    long count = 0;
    for (int k = 1; k <= mN; ++k) {
      for (final Z q : mInverse.get(k - 1)) {
        for (final Z r : mInverse.get(2 * mN - k - 1)) {
          if ((k < mN || q.compareTo(r) < 0) && q.gcd(r).isOne()) {
            ++count;
          }
        }
      }
    }
    return Z.valueOf(count);
  }
}
