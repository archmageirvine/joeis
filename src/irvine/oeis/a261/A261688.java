package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A261688 Values of g-hat_3(n), a sum involving Stirling numbers of the first kind.
 * @author Gregory Morse
 */
public class A261688 extends Sequence0 {

  private final int mShift;
  private int mN = -1;

  protected A261688(final int shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A261688() {
    this(3);
  }

  @Override
  public Z next() {
    final int n = ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, Binomial.binomial(2L * n - mShift, n - k).multiply(Functions.STIRLING1.z(n + k, k)));
    }
    return sum;
  }
}
