package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A045694 Number of ternary words of length n (beginning with 0) with autocorrelation function 2^(n-1).
 * @author Sean A. Irvine
 */
public class A045694 extends CachedSequence {

  /** Construct the sequence. */
  public A045694() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    final Z t = a(n - 1).multiply(3);
    return (n & 1) == 0 ? t.subtract(a(n / 2)) : t;
  }
}
