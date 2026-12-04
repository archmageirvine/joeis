package irvine.oeis.a400;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400094 Area - perimeter of primitive Pythagorean triples.
 * @author Sean A. Irvine
 */
public class A400094 extends Sequence1 {

  // After Robert Israel

  private final TreeSet<Z> mA = new TreeSet<>();
  private long mU = 1;

  private Z candidate(final long u, final long v) {
    return Z.valueOf(u).multiply(v + u).multiply(Z.valueOf(u).multiply(v).subtract(Z.valueOf(v).square()).subtract(2));
  }

  private void addRow(final long u) {
    for (long v = 1 + (u & 1); v < u; v += 2) {
      if (Functions.GCD.l(u, v) == 1) {
        mA.add(candidate(u, v));
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      final Z lowerBound = Z.valueOf(mU).multiply(mU + 1).multiply(mU - 3);
      if (mA.isEmpty() || lowerBound.compareTo(mA.first()) <= 0) {
        addRow(mU++);
      } else {
        return mA.pollFirst();
      }
    }
  }
}
