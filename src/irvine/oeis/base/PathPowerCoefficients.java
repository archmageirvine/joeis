package irvine.oeis.base;

import irvine.math.z.Z;

/**
 * Coefficients of powers of q, where q = z(1 + b*q + q^2) and b is zero or one.
 * @author Gregory Morse
 */
final class PathPowerCoefficients {

  private final boolean mLevel;
  private int mN = 0;
  private Z[] mPolynomial = {Z.ONE};

  PathPowerCoefficients(final boolean level) {
    mLevel = level;
  }

  int degree() {
    return mN;
  }

  void advance() {
    final Z[] next = new Z[mPolynomial.length + 2];
    for (int j = 0; j < next.length; ++j) {
      next[j] = at(j).add(at(j - 2));
      if (mLevel) {
        next[j] = next[j].add(at(j - 1));
      }
    }
    mPolynomial = next;
    ++mN;
  }

  private Z at(final int j) {
    return j < 0 || j >= mPolynomial.length ? Z.ZERO : mPolynomial[j];
  }

  Z coefficient(final int power) {
    if (mN == 0) {
      return power == 0 ? Z.ONE : Z.ZERO;
    }
    // Lagrange inversion: [z^n] q^k = (k/n) [t^(n-k)] (1 + b*t + t^2)^n.
    return power <= 0 || power > mN ? Z.ZERO : at(mN - power).multiply(power).divide(mN);
  }
}
