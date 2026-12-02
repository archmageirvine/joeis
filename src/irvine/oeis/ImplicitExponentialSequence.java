package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Coefficients of A(x) subject to [x^n] exp(n^p x - n^q A(x)) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class ImplicitExponentialSequence extends Sequence1 {
  private final int mP;
  private final int mQ;
  private final List<Z> mA = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param p exponent of the linear coefficient
   * @param q exponent of the series multiplier
   */
  protected ImplicitExponentialSequence(final int p, final int q) {
    mP = p;
    mQ = q;
    mA.add(Z.ZERO);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    final Z scale = Z.valueOf(n).pow(mQ);
    // Use factorial-scaled coefficients of the exponential of the truncated series.
    final Z[] egf = new Z[n];
    for (int k = 1; k < n; ++k) {
      egf[k] = mA.get(k).multiply(Functions.FACTORIAL.z(k)).multiply(scale).negate();
    }
    if (n > 1) {
      egf[1] = egf[1].add(Z.valueOf(n).pow(mP));
    }
    final Z[] exp = new Z[n + 1];
    exp[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      Z s = Z.ZERO;
      for (int j = 1; j <= Math.min(k, n - 1); ++j) {
        s = s.add(Binomial.binomial(k - 1, j - 1).multiply(egf[j]).multiply(exp[k - j]));
      }
      exp[k] = s;
    }
    final Z t = n == 1 ? Z.ONE : exp[n].divide(Functions.FACTORIAL.z(n).multiply(scale));
    mA.add(t);
    return t;
  }
}
