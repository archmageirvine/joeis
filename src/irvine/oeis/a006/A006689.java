package irvine.oeis.a006;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006689 Number of deterministic, completely-defined, initially-connected finite automata with 2 inputs and n unlabeled states.
 * @author Sean A. Irvine
 */
public class A006689 extends CachedSequence {

  /** Construct the sequence. */
  public A006689() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    final Z zn = Z.valueOf(n);
    Q sum = Q.ZERO;
    Z f = Z.ONE;
    for (int k = 1; k < n; ++k) {
      f = f.multiply(k);
      sum = sum.add(new Q(zn.pow(2L * k).multiply(a(n - k)), f));
    }
    return new Q(zn.pow(2L * n), f).subtract(sum).toZ();
  }
}
