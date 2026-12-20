package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005388 Number of degree-n permutations of order a power of 2.
 * @author Sean A. Irvine
 */
public class A005388 extends CachedSequence {

  // After Alois P. Heinz

  /** Construct the sequence. */
  public A005388() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; j <<= 1) {
      Z t = Z.ONE;
      for (int i = 1; i < j; ++i) {
        t = t.multiply(n - i);
      }
      sum = sum.add(t.multiply(a(n - j)));
    }
    return sum;
  }
}
