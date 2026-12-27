package irvine.oeis.gf;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Coefficient of x^n/n! in exp(2^n f(x)) for an odd exponential generating function f.
 * @author Gregory Morse
 */
public class IndividuallyScaledExponential extends Sequence0 {

  private final Sequence mOddDerivatives;
  private final ArrayList<Z> mDerivatives = new ArrayList<>();
  private final ArrayList<Z[]> mBell = new ArrayList<>();

  /**
   * Construct the transform.
   * @param oddDerivatives derivatives of f at zero of orders 1, 3, 5, ...
   */
  protected IndividuallyScaledExponential(final Sequence oddDerivatives) {
    mOddDerivatives = oddDerivatives;
  }

  @Override
  public Z next() {
    final int n = mBell.size();
    if ((n & 1) == 1) {
      mDerivatives.add(mOddDerivatives.next());
    }
    final Z[] row = new Z[n + 1];
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      Z v = Z.ZERO;
      for (int j = 1; j <= n - k + 1; j += 2) {
        v = v.add(Binomial.binomial(n - 1, j - 1).multiply(mDerivatives.get(j / 2)).multiply(mBell.get(n - j)[k - 1]));
      }
      row[k] = v;
    }
    mBell.add(row);
    Z result = Z.ZERO;
    for (int k = n; k >= 0; --k) {
      result = result.shiftLeft(n).add(row[k]);
    }
    return result;
  }
}
