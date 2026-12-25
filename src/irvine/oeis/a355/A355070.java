package irvine.oeis.a355;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A355070 G.f.: Sum_{n&gt;=0} a(n)*x^n/(n!*3^(n*(n-1)/2)) = log( Sum_{n&gt;=0} x^n/(n!*3^(n*(n-1)/2)) ).
 * @author Gregory Morse
 */
public class A355070 extends Sequence0 {

  private final Z mBase;
  private final boolean mLogarithm;
  private final List<Z> mTerms = new ArrayList<>();

  /** Construct the sequence. */
  public A355070() {
    this(3, true);
  }

  /**
   * Construct the scaled formal series.
   * @param base base used in the triangular coefficient scaling
   * @param logarithm true for the logarithm, false for the exponential
   */
  protected A355070(final long base, final boolean logarithm) {
    mBase = Z.valueOf(base);
    mLogarithm = logarithm;
  }

  private Z weight(final int n, final int k) {
    return Binomial.binomial(n - 1, k - 1).multiply(mBase.pow((long) k * (n - k)));
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z total = Z.ONE;
    if (mLogarithm) {
      if (n == 0) {
        total = Z.ZERO;
      }
      for (int k = 1; k < n; ++k) {
        total = total.subtract(weight(n, k).multiply(mTerms.get(k)));
      }
    } else if (n > 0) {
      total = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        total = total.add(weight(n, k).multiply(mTerms.get(n - k)));
      }
    }
    mTerms.add(total);
    return total;
  }
}
