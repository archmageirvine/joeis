package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A038372 Largest subset of integers [ 1...n ] such that no member divides two others.
 * @author Gregory Morse
 */
public class A038372 extends Sequence1 {

  private int mN = 0;
  private int mBest = 0;

  private boolean remove(final boolean[] omitted, final int k, final int start, final int budget) {
    omitted[k] = true;
    final boolean ok = search(omitted, start, budget - 1);
    omitted[k] = false;
    return ok;
  }

  private boolean search(final boolean[] omitted, final int start, final int budget) {
    for (int d = start; d <= mN / 3; ++d) {
      if (!omitted[d]) {
        int first = 0;
        for (int k = 2 * d; k <= mN; k += d) {
          if (!omitted[k]) {
            if (first != 0) {
              // Every feasible subset omits at least one of this triple.
              return budget > 0 && (remove(omitted, d, d + 1, budget)
                || remove(omitted, first, d, budget) || remove(omitted, k, d, budget));
            }
            first = k;
          }
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    // Deleting n from an optimal set shows the maximum grows by at most one.
    ++mN;
    if (search(new boolean[mN + 1], 1, mN - mBest - 1)) {
      ++mBest;
    }
    return Z.valueOf(mBest);
  }
}
