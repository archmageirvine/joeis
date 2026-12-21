package irvine.oeis.a403;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403478 Numbers that are the perimeter + inradius of at least one primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A403478 extends Sequence1 {

  private final TreeSet<Z> mValues = new TreeSet<>();
  private int mU = 1;

  private void generate() {
    ++mU;
    final Z u = Z.valueOf(mU);
    final Z u2 = u.square().multiply2();
    for (int v = 1 + (mU & 1); v < mU; v += 2) {
      if (Functions.GCD.l(mU, v) == 1) {
        final Z w = u2.add(u.multiply(3L * v)).subtract((long) v * v);
        mValues.add(w);
      }
    }
  }

  @Override
  public Z next() {
    while (mValues.isEmpty()) {
      generate();
    }
    final Z res = mValues.pollFirst();
    generate();
    return res;
  }
}
