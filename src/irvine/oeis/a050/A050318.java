package irvine.oeis.a050;

import irvine.math.dirichlet.Dgf;
import irvine.math.dirichlet.Ds;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050318 a(n) is the number of ways to write n as an mterm, where an mterm is an unordered sum which is either 2, or 1 + an unordered product of mterms.
 * @author Sean A. Irvine
 */
public class A050318 extends CachedSequence {

  /** Construct the sequence. */
  public A050318() {
    super(2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 4) {
      return Z.ONE;
    }
    Ds series = Dgf.one();
    for (int k = 2; k < n; ++k) {
      series = Dgf.multiply(series, Dgf.pow(Dgf.zetam(k), a(k)));
    }
    return series.coeff(n - 1);
  }
}
