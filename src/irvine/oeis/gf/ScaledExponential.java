package irvine.oeis.gf;

import irvine.math.z.Z;

/**
 * Factorial-scaled coefficients of a unit series from its logarithmic derivative.
 * @author Gregory Morse
 */
final class ScaledExponential {

  private ScaledExponential() { }

  // With d[k] = [x^k] x F'/F, compute k! [x^k] F without rational arithmetic.
  static Z[] coefficients(final Z[] d) {
    final Z[] f = new Z[d.length];
    f[0] = Z.ONE;
    for (int k = 1; k < d.length; ++k) {
      Z sum = d[k];
      for (int j = 1; j < k; ++j) {
        sum = sum.multiply(j).add(d[k - j].multiply(f[j]));
      }
      f[k] = sum;
    }
    return f;
  }
}
