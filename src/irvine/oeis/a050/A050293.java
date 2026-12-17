package irvine.oeis.a050;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050293 Number of 3-fold-free subsets of {1, 2, ..., n}.
 * @author Sean A. Irvine
 */
public class A050293 extends CachedSequence {

  /** Construct the sequence. */
  public A050293() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 1) {
      return Z.TWO;
    }
    final int k = Functions.VALUATION.i(n, 3);
    return a(n - 1).multiply(Functions.FIBONACCI.z(k + 3)).divide(Functions.FIBONACCI.z(k + 2));
  }
}
