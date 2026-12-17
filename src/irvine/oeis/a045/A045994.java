package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001006;

/**
 * A045994 a(0)=1, a(n) = M(n) + Sum_{k=1..n-1} M(k)*a(n-k-1), where M(n) are the Motzkin numbers (A001006).
 * @author Sean A. Irvine
 */
public class A045994 extends CachedSequence {

  private final DirectSequence mMotzkin = DirectSequence.create(new A001006());

  /** Construct the sequence. */
  public A045994() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = mMotzkin.a(n);
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mMotzkin.a(k).multiply(a(n - k - 1)));
    }
    return sum;
  }
}
