package irvine.oeis.a105;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A105521 Sums of area and perimeter of primitive Pythagorean triples.
 * @author Sean A. Irvine
 */
public class A105521 extends Sequence1 {

  private final TreeSet<Z> mA = new TreeSet<>();
  private long mU = 1;

  private Z lowerBound(final long u) {
    final Z t = Z.valueOf(u);
    return t.multiply(t.add(1).square());
  }

  private void addRow(final long u) {
    for (long v = 1 + (u & 1); v < u; v += 2) {
      if (Functions.GCD.l(u, v) == 1) {
        final Z t = Z.valueOf(u);
        final Z w = Z.valueOf(v);
        final Z a = t.multiply(t.add(w)).multiply(t.multiply(w).subtract(w.square()).add(2));
        mA.add(a);
      }
    }
  }

  @Override
  public Z next() {
    while (mA.isEmpty() || lowerBound(mU).compareTo(mA.first()) <= 0) {
      addRow(mU++);
    }
    return mA.pollFirst();
  }
}
