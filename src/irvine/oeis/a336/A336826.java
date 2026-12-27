package irvine.oeis.a336;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A336826 Bogot\u00e1 numbers: numbers k such that k = m*p(m) where p(m) is the digital product of m.
 * @author Sean A. Irvine
 */
public class A336826 extends Sequence1 {

  private final TreeSet<Z> mA = new TreeSet<>();
  private Z mLimit = Z.ZERO;

  private void generate(final Z prefix, final Z product, final Z limit) {
    final Z base = prefix.multiply(10);
    for (int d = 1; d <= 9; ++d) {
      final Z n = base.add(d);
      final Z p = product.multiply(d);
      final Z t = n.multiply(p);
      if (t.compareTo(limit) > 0) {
        break;
      }
      if (t.compareTo(mLimit) > 0) {
        mA.add(t);
      }
      generate(n, p, limit);
    }
  }

  @Override
  public Z next() {
    if (mLimit.isZero()) {
      mA.add(Z.ONE);
      mLimit = Z.ONE;
      return Z.ZERO;
    }
    while (mA.isEmpty()) {
      // Appending a nonzero digit strictly increases n times its digit product.
      final Z limit = mLimit.multiply2();
      generate(Z.ZERO, Z.ONE, limit);
      mLimit = limit;
    }
    return mA.pollFirst();
  }
}
