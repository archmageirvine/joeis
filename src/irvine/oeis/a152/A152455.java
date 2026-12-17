package irvine.oeis.a152;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A152455 a(n) = minimal integer m such that there exists an m X m integer matrix of order n.
 * @author Sean A. Irvine
 */
public class A152455 extends CachedSequence {

  /** Construct the sequence. */
  public A152455() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.valueOf(n - 1);
    }
    final Z[] m = Jaguar.factor(n).toZArray();
    if (m.length == 1) {
      // i.e. n == p^a
      return Functions.PHI.z(n);
    }
    final int p = m[0].intValueExact();
    int s = 1;
    int t = n;
    while (t % p == 0) {
      t /= p;
      s *= p;
    }
    // (p, q) == 1
    assert Functions.GCD.i(s, t) == 1;
    return s == 2 ? a(t) : a(s).add(a(t));
  }
}
