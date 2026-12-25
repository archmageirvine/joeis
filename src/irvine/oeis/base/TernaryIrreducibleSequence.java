package irvine.oeis.base;

import irvine.math.group.GaloisField;
import irvine.math.polynomial.IrreduciblePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.PolynomialFactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Ternary encodings of irreducible polynomials.
 * @author Gregory Morse
 */
public class TernaryIrreducibleSequence extends Sequence1 {

  private static final GaloisField FIELD = new GaloisField(3);
  private final boolean mFinite;
  private Z mN = Z.TWO;

  /**
   * Select the coefficient field.
   * @param finite true for GF(3), false for Q
   */
  protected TernaryIrreducibleSequence(final boolean finite) {
    mFinite = finite;
  }

  private boolean irreducible(final String s) {
    if (mFinite) {
      final int[] c = new int[s.length()];
      for (int j = 0; j < c.length; ++j) {
        c[j] = s.charAt(c.length - 1 - j) - '0';
      }
      return c.length == 2 || IrreduciblePolynomials.isIrreducible(FIELD, Polynomial.create(c));
    }
    final Q[] c = new Q[s.length()];
    for (int j = 0; j < c.length; ++j) {
      c[j] = Q.valueOf(s.charAt(c.length - 1 - j) - '0');
    }
    final PolynomialFactorSequence factors = new PolynomialFactorSequence(Polynomial.create(c));
    return factors.size() == 1 && factors.exponent(0) == 1;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!irreducible(mN.toString(3)));
    return mN;
  }
}
