package irvine.oeis.a052;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A052848 Number of ordered set partitions with a designated element in each block and no block containing less than two elements.
 * @author Sean A. Irvine
 */
public class A052848 extends CachedSequence {

  // After Alois P. Heinz

  /** Construct the sequence. */
  public A052848() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 2; j <= n; ++j) {
      sum = sum.add(a(n - j).multiply(Binomial.binomial(n, j)).multiply(j));
    }
    return sum;
  }
}
