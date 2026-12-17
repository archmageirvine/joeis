package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A045692 Number of binary words of length n (beginning 0) with autocorrelation function 2^(n-1)+2.
 * @author Sean A. Irvine
 */
public class A045692 extends CachedSequence {

  /** Construct the sequence. */
  public A045692() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 4) {
      return n <= 3 ? Z.ZERO : Z.ONE;
    }
    final Z t = a(n - 1).multiply2();
    return (n & 1) == 0 ? t.subtract(a(n / 2)).subtract(a(n / 2 + 1)) : t.add(a((n + 1) / 2).multiply2());
  }
}
