package irvine.oeis.a357;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A357228 a(n) = coefficient of x^(2*n-1)/(2*n-1)! in the odd function A(x) = Integral Product_{n&gt;=1} 1/(1 - x^(2*n))^((2*n-1)/(2*n)) dx.
 * @author Gregory Morse
 */
public class A357228 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final boolean mPlus;

  /**
   * Construct the series.
   * @param plus use a plus sign in the denominator
   */
  protected A357228(final boolean plus) {
    mPlus = plus;
  }

  /** Construct the sequence. */
  public A357228() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Coefficient of x^(2n) in x*A''/A'.
    Z log = Z.ZERO;
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        log = log.add(mPlus && ((n / d) & 1) != 0 ? 1 - 2L * d : 2L * d - 1);
      }
    }
    mLog.add(log);
    Z sum = Z.ZERO;
    Z ratio = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      final long j = 2L * (n - k) + 1;
      ratio = ratio.multiply(j).multiply(j + 1);
      sum = sum.add(mLog.get(k - 1).multiply(ratio).multiply(mA.get(n - k)));
    }
    final Z a = sum.divide(2L * n);
    mA.add(a);
    return a;
  }
}
