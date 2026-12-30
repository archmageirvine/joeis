package irvine.oeis.a180;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000166;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A180192 Triangle read by rows: T(n,k) is the number of permutations of [n] having k fixed blocks.
 * @author Gregory Morse
 */
public class A180192 extends BaseTriangle {

  private final DirectSequence mDerangements = DirectSequence.forceCreate(0, new A000166());

  /** Construct the sequence. */
  public A180192() {
    super(0, 0, 0, n -> 1 + (n + 1) / 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return mDerangements.a(n);
    }
    Z sum = Z.ZERO;
    for (int j = k; j <= n + 1 - k; ++j) {
      sum = sum.add(Binomial.binomial(j - 1, k - 1).multiply(Binomial.binomial(n + 1 - j, k)).multiply(mDerangements.a(n - j)));
    }
    return sum;
  }
}
