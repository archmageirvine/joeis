package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403728 Symmetric array read by antidiagonals: A(n,m) is the distinguishing number of the action of the Cartesian product of two symmetric groups S_n \u00d7 S_m on [n] \u00d7 [m].
 * @author Sean A. Irvine
 */
public class A403728 extends Sequence1 {

  // Cache of f(k,n), indexed first by k, then by n.
  private final Map<Integer, ArrayList<Integer>> mF = new HashMap<>();

  // Current antidiagonal and position within it.
  private int mN = 1;
  private int mM = 0;

  private int f(final int k, final int n) {
    if (n <= k) {
      return 1;
    }
    final ArrayList<Integer> values = mF.computeIfAbsent(k, key -> {
      final ArrayList<Integer> v = new ArrayList<>();
      v.add(0);
      return v;
    });
    while (values.size() <= n) {
      final int i = values.size();
      int v = 2;
      while (Z.valueOf(i).compareTo(Z.valueOf(k).pow(v).subtract(Z.valueOf(f(k, v)))) > 0) {
        ++v;
      }
      values.add(v);
    }
    return values.get(n);
  }

  /**
   * Compute A(n,m).
   * @param n first argument
   * @param m second argument
   * @return A(n,m)
   */
  private Z a(final int n, final int m) {
    if (n == 1) {
      return Z.valueOf(m);
    }
    if (m == 1) {
      return Z.valueOf(n);
    }
    for (int k = 2; ; ++k) {
      final int v = f(k, n);
      if (v <= m) {
        final Z upper = Z.valueOf(k).pow(n).subtract(Z.valueOf(v));
        if (Z.valueOf(m).compareTo(upper) <= 0) {
          return Z.valueOf(k);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return a(mN - mM + 1, mM);
  }
}
