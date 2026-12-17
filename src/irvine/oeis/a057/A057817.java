package irvine.oeis.a057;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A057817 Moebius invariant of cographic hyperplane arrangement for complete graph K_n. Also value of Tutte dichromatic polynomial T_G(0,1) for G=K_n. Also alternating sum F_{n,1} - F_{n,2} + F_{n,3} - ..., where F_{n,k} is the number of labeled forests on n nodes with k connected components.
 * @author Sean A. Irvine
 */
public class A057817 extends CachedSequence {

  /** Construct the sequence. */
  public A057817() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    Z sum = Z.valueOf(n).pow(n - 2);
    for (int k = 1; k < n; ++k) {
      sum = sum.subtract(Binomial.binomial(n - 1, k - 1).multiply(Z.valueOf(k).pow(k - 2)).multiply(a(n - k)));
    }
    return sum;
  }
}
