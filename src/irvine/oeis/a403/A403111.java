package irvine.oeis.a403;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403111 Numbers that are area - hypotenuse of a primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A403111 extends Sequence1 {

  private final TreeSet<Z> mSet = new TreeSet<>();
  private int mU = 2;

  private static Z g(final int u, final int v) {
    final Z uz = Z.valueOf(u);
    final Z vz = Z.valueOf(v);
    final Z u2 = uz.square();
    final Z v2 = vz.square();
    return u2.subtract(v2).multiply(uz).multiply(vz).subtract(u2).subtract(v2);
  }

  // Lower bound for all admissible v at this u.
  private static Z lowerBound(final int u) {
    return (u & 1) == 0 ? g(u, 1) : g(u, u - 1);
  }

  // Add all values corresponding to a particular u.
  private void addRow(final int u) {
    for (int v = 1 + (u & 1); v < u; v += 2) {
      if (Functions.GCD.i(u, v) == 1) {
        mSet.add(g(u, v));
      }
    }
  }

  // Minimum lower bound among all as-yet-unprocessed u.
  private Z nextLowerBound() {
    final int even = (mU & 1) == 0 ? mU : mU + 1;
    final int odd = (mU & 1) == 1 ? mU : mU + 1;
    return lowerBound(even).min(lowerBound(odd));
  }

  @Override
  public Z next() {
    while (mSet.isEmpty() || nextLowerBound().compareTo(mSet.first()) <= 0) {
      addRow(mU++);
    }
    return mSet.pollFirst();
  }
}
