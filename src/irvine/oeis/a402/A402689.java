package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402689 Numbers that are the area - inradius of a primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A402689 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private Z mBound = Z.ONE;
  private int mN;

  private static Z g(final long u, final long v) {
    final Z zu = Z.valueOf(u);
    final Z zv = Z.valueOf(v);
    return zv.multiply(zu.multiply(zu).add(zu.multiply(zv)).subtract(Z.ONE)).multiply(u - v);
  }

  private void generate() {
    final TreeSet<Z> set = new TreeSet<>();
    for (long u = 2; g(u, 1).compareTo(mBound) <= 0; ++u) {
      final long start = 1 + (u & 1);
      for (long v = start; v < u; v += 2) {
        final Z b = g(u, v);
        if (b.compareTo(mBound) > 0) {
          break;
        }
        if (Functions.GCD.l(u, v) == 1) {
          set.add(b);
        }
      }
      for (long v = u - 1; v >= start; v -= 2) {
        final Z b = g(u, v);
        if (b.compareTo(mBound) > 0) {
          break;
        }
        if (Functions.GCD.l(u, v) == 1) {
          set.add(b);
        }
      }
    }
    mTerms.clear();
    mTerms.addAll(set);
  }

  @Override
  public Z next() {
    while (mN >= mTerms.size()) {
      mBound = mBound.multiply2();
      generate();
    }
    return mTerms.get(mN++);
  }
}
